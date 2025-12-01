package boje;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JButton;
import javax.swing.JColorChooser;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Boje {

	private JFrame frame;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Boje window = new Boje();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Boje() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 738, 512);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(null);
		
		JButton btn1 = new JButton("DUGME 1");
		btn1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color c= JColorChooser.showDialog(btn1, "Izaberi boju", btn1.getBackground());
				if(c!=null)
					btn1.setBackground(c);
			}
		});
		btn1.setFont(new Font("Arial", Font.PLAIN, 28));
		btn1.setBounds(215, 65, 300, 106);
		frame.getContentPane().add(btn1);
		
		JButton btn2 = new JButton("DUGME 2");
		btn2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Color c1=JColorChooser.showDialog(btn2, "Izaberi boju", btn2.getBackground());
				if(c1!=null)
					btn2.setBackground(c1);
			}
		});
		btn2.setFont(new Font("Arial", Font.PLAIN, 28));
		btn2.setBounds(215, 271, 300, 106);
		frame.getContentPane().add(btn2);
	}
}
