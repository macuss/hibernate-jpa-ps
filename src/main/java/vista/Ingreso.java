package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import java.awt.SystemColor;
import javax.swing.border.EtchedBorder;
import javax.swing.JButton;
import java.awt.Color;
import javax.swing.JPasswordField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ingreso extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField tf_user;
	private JPasswordField tf_pass;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ingreso frame = new Ingreso();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public Ingreso() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1063, 735);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Gestor de Escenarios de Prueba");
		lblNewLabel.setFont(new Font("Unispace", Font.PLAIN, 30));
		lblNewLabel.setBounds(220, 27, 636, 55);
		contentPane.add(lblNewLabel);
		
		JPanel panel = new JPanel();
		panel.setBorder(new EtchedBorder(EtchedBorder.LOWERED, null, null));
		panel.setForeground(SystemColor.activeCaption);
		panel.setBounds(54, 151, 914, 251);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JLabel lblNewLabel_1 = new JLabel("Ingresar al Sistema");
		lblNewLabel_1.setFont(new Font("Unispace", Font.PLAIN, 18));
		lblNewLabel_1.setBounds(302, 27, 224, 22);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_2 = new JLabel("usuario");
		lblNewLabel_2.setFont(new Font("Unispace", Font.PLAIN, 12));
		lblNewLabel_2.setBounds(302, 76, 89, 22);
		panel.add(lblNewLabel_2);
		
		JLabel lblNewLabel_3 = new JLabel("contraseña");
		lblNewLabel_3.setFont(new Font("Unispace", Font.PLAIN, 12));
		lblNewLabel_3.setBounds(302, 124, 114, 22);
		panel.add(lblNewLabel_3);
		
		tf_user = new JTextField();
		tf_user.setFont(new Font("Tahoma", Font.PLAIN, 18));
		tf_user.setBounds(414, 73, 177, 28);
		panel.add(tf_user);
		tf_user.setColumns(10);
		
		JButton btn_Ingresar = new JButton("Ingresar");
		btn_Ingresar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				GestorProyectos gestor = new GestorProyectos();
				gestor.setVisible(true);
				
			}
		});
		btn_Ingresar.setBackground(Color.GREEN);
		btn_Ingresar.setFont(new Font("Unispace", Font.PLAIN, 12));
		btn_Ingresar.setBounds(414, 175, 177, 34);
		panel.add(btn_Ingresar);
		
		tf_pass = new JPasswordField();
		tf_pass.setBounds(414, 122, 177, 28);
		panel.add(tf_pass);
		
		JButton btn_salir = new JButton("SALIR");
		btn_salir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				Ingreso.this.dispose();
			}
		});
		btn_salir.setBackground(Color.RED);
		btn_salir.setFont(new Font("Unispace", Font.PLAIN, 18));
		btn_salir.setBounds(813, 606, 155, 35);
		contentPane.add(btn_salir);

	}
}
