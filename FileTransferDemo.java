import java.awt.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.*;
import javax.swing.plaf.ComboBoxUI;

public class FileTransferDemo extends JFrame {

    File file;
    FileInputStream inSource;
    FileOutputStream outDestination;

    JLabel lbMessage, lbSource, lbDestination;
    JTextField tfSource, tfDestination;
    JButton btnSource, btnDestination, btnTransfer, btnReset;
    JProgressBar progressBar;

    public FileTransferDemo() {
        super();

        this.setTitle("File Data Transfer Application Using Swing");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setLayout(new GridBagLayout());

        GridBagConstraints gbc = new GridBagConstraints();

        this.setSize(400, 150);
        this.setLocationRelativeTo(null);

        this.lbSource = new JLabel("Select File");
        this.setConstraints(gbc, 0, 0);
        this.add(this.lbSource, gbc);

        this.tfSource = new JTextField(15);
        this.tfSource.setEditable(false);
        this.setConstraints(gbc, 1, 0);
        this.add(this.tfSource, gbc);

        this.btnSource = new JButton("Source File");
        this.setConstraints(gbc, 2, 0);
        this.add(this.btnSource, gbc);

        this.lbDestination = new JLabel("Select Destination");
        this.setConstraints(gbc, 0, 1);
        this.add(this.lbDestination, gbc);

        this.tfDestination = new JTextField(15);
        this.tfDestination.setEditable(false);
        this.setConstraints(gbc, 1, 1);
        this.add(this.tfDestination, gbc);

        this.btnDestination = new JButton("Destination");
        this.setConstraints(gbc, 2, 1);
        this.add(this.btnDestination, gbc);

        this.btnTransfer = new JButton("Transfer", null);
        this.setConstraints(gbc, 0, 2);
        this.add(this.btnTransfer, gbc);

        this.btnReset = new JButton("Reset");
        this.setConstraints(gbc, 2, 2);
        this.add(this.btnReset, gbc);

        progressBar = new JProgressBar();
        progressBar.setBounds(50, 100, 200, 20);
        progressBar.setMaximum(0);
        progressBar.setMaximum(100);
        progressBar.setStringPainted(true);
        this.setConstraints(gbc, 1, 2);
        this.add(this.progressBar, gbc);

        btnSource.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                int returnValue = fileChooser.showOpenDialog(null);

                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File selectedFile = fileChooser.getSelectedFile();
                    tfSource.setText(selectedFile.getAbsolutePath());
                }
            }
        });

        btnDestination.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                JFileChooser fileChooser = new JFileChooser();
                fileChooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);

                int returnValue = fileChooser.showOpenDialog(null);

                if (returnValue == JFileChooser.APPROVE_OPTION) {
                    File selectedDirectory = fileChooser.getSelectedFile();
                    tfDestination.setText(selectedDirectory.getAbsolutePath());
                }
            }
        });

        btnReset.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                tfSource.setText("");
                tfDestination.setText("");
                progressBar.setValue(0);
            }
        });

        btnTransfer.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                String sourcePath = tfSource.getText();
                String destinationPath = tfDestination.getText();

                if (sourcePath.isEmpty() || destinationPath.isEmpty()) {
                    JOptionPane.showMessageDialog(
                            null,
                            "Please select source and destination paths."
                    );
                    return;
                }

                Thread transferThread = new Thread(new Runnable() {
                    public void run() {
                        try {

                            file = new File(sourcePath);
                            inSource = new FileInputStream(file);

                            File destinationDir = new File(destinationPath);

                            if (!destinationDir.exists()) {
                                destinationDir.mkdirs();
                            }

                            String destinationFile =
                                    destinationPath + "\\" + file.getName();

                            outDestination = new FileOutputStream(destinationFile);

                            long fileSize = file.length();
                            long totalBytesRead = 0;

                            int bytesRead;
                            byte[] buffer = new byte[1024];

                            while ((bytesRead = inSource.read(buffer)) > 0) {

                                outDestination.write(buffer, 0, bytesRead);

                                totalBytesRead += bytesRead;

                                int progress =
                                        (int) ((totalBytesRead * 100) / fileSize);

                                progressBar.setValue(progress);

                                Thread.sleep(500);
                            }

                            inSource.close();
                            outDestination.close();

                            JOptionPane.showMessageDialog(
                                    null,
                                    "File transfer completed successfully."
                            );

                        } catch (Exception ex) {

                            JOptionPane.showMessageDialog(
                                    null,
                                    "Error during file transfer: " + ex.getMessage()
                            );
                        }
                    }
                });

                transferThread.start();
            }
        });
    }

    public static void main(String[] args) {
        new FileTransferDemo().setVisible(true);
    }

    private void setConstraints(GridBagConstraints gbc, int x, int y) {

        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = x;
        gbc.gridy = y;
        gbc.gridheight = 1;
        gbc.gridwidth = 1;
        gbc.ipadx = 0;
        gbc.ipady = 0;
        gbc.weightx = 0;
        gbc.weighty = 0.5;
    }
}