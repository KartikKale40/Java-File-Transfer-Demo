import java.awt.*;
import java.io.*;
import javax.swing.*;
import java.awt.event.*;

public class FileTransferDemo extends JFrame {
    File file;
    FileInputStream inSource;
    FileOutputStream outDestination;
    JLabel lbMessage,lbSource,lbDestination;
    JTextField tfSource,tfDestination;
    JButton btnSource,btnDestination,btnTransfer;
    JProgressBar progressBar;

   

    /**
     * 
     */
    public FileTransferDemo() {
        super();
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(true);
        this.setLayout(new FlowLayout());
        this.setSize(400,250);

        this.lbSource = new JLabel("Select File");
        this.add(this.lbSource);

        this.tfSource = new JTextField(15);
        this.add(this.tfSource);

        this.btnSource = new JButton("Source File");
        this.add(this.btnSource);

        this.lbDestination = new JLabel("Select Destination");
        this.add(this.lbDestination);

        this.tfDestination = new JTextField(15);
        this.add(this.tfDestination);

        this.btnDestination = new JButton("Destination");
        this.add(this.btnDestination);

        this.btnTransfer = new JButton("Transfer", null);
        this.add(this.btnTransfer);

        progressBar = new JProgressBar();
        progressBar.setBounds(50,100,200,20);
        progressBar.setMaximum(0);
        progressBar.setMaximum(100);
        progressBar.setStringPainted(true);
        this.add(this.progressBar);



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



       
      
        
    } 


    public static void main(String [] args){
        
        new FileTransferDemo().setVisible(true);
    }
}