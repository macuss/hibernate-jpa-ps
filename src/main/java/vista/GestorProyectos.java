package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.UIManager;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JComboBox;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JList;

public class GestorProyectos extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					GestorProyectos frame = new GestorProyectos();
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
	public GestorProyectos() {
		setTitle("Gestor de Proyectos");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1027, 780);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		JPanel panel = new JPanel();
		panel.setBorder(UIManager.getBorder("DesktopIcon.border"));
		panel.setForeground(Color.BLACK);
		panel.setBounds(256, 64, 526, 177);
		contentPane.add(panel);
		panel.setLayout(null);
		
		JButton btnNewButton = new JButton("Crear Proyecto 🟥");
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrearProyecto proyecto = new CrearProyecto();
				proyecto.setVisible(true);
			}
		});
		btnNewButton.setBackground(new Color(0, 0, 205));
		btnNewButton.setBounds(185, 11, 169, 45);
		panel.add(btnNewButton);
		
		JButton btnNewButton_1 = new JButton("Crear Escenario ⏩");
		btnNewButton_1.setBackground(Color.CYAN);
		btnNewButton_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				CrearEscenario escenario = new CrearEscenario();
				escenario.setVisible(true);
			}
		});
		btnNewButton_1.setBounds(185, 67, 169, 40);
		panel.add(btnNewButton_1);
		
		JButton btnNewButton_1_1 = new JButton("Crear Caso de Prueba 🔶");
		btnNewButton_1_1.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				CrearCasoDePrueba caso = new CrearCasoDePrueba();
				caso.setVisible(true);
			}
		});
		btnNewButton_1_1.setBackground(Color.RED);
		btnNewButton_1_1.setForeground(Color.DARK_GRAY);
		btnNewButton_1_1.setBounds(185, 118, 169, 45);
		panel.add(btnNewButton_1_1);
		
		JLabel lblNewLabel = new JLabel("Gestión de Proyectos y Escenarios de Prueba");
		lblNewLabel.setFont(new Font("Unispace", Font.PLAIN, 24));
		lblNewLabel.setBounds(159, 11, 668, 42);
		contentPane.add(lblNewLabel);
		
		JPanel panel_1 = new JPanel();
		panel_1.setBorder(UIManager.getBorder("CheckBox.border"));
		panel_1.setBounds(256, 309, 526, 341);
		contentPane.add(panel_1);
		panel_1.setLayout(null);
		
		JComboBox cbProyectos = new JComboBox();
		cbProyectos.setModel(new DefaultComboBoxModel(new String[] {"Mis proyectos", "proyecto 1", "proyecto 2", "proyecto 3"}));
		cbProyectos.setFont(new Font("Unispace", Font.PLAIN, 17));
		cbProyectos.setBounds(53, 43, 351, 22);
		panel_1.add(cbProyectos);
		
		JComboBox<String> cbEscenarios = new JComboBox<>();
		cbEscenarios.setModel(new DefaultComboBoxModel<>(new String[] {"Mis Escenarios", "escenario 1", "escenario 2"}));
		cbEscenarios.setFont(new Font("Unispace", Font.PLAIN, 17));
		cbEscenarios.setBounds(53, 103, 351, 22);
		panel_1.add(cbEscenarios);
		
		JComboBox<String> cbCasos = new JComboBox<String>();
		cbCasos.setModel(new DefaultComboBoxModel(new String[] {"Mis Casos de Prueba", "prueba 1", "prueba 2", "prueba 3"}));
		cbCasos.setFont(new Font("Unispace", Font.PLAIN, 17));
		cbCasos.setBounds(53, 171, 351, 22);
		panel_1.add(cbCasos);
		
		JButton btnNewButton_2 = new JButton("Ver!");
		btnNewButton_2.setFont(new Font("Unispace", Font.PLAIN, 18));
		btnNewButton_2.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnNewButton_2.setBounds(184, 252, 149, 50);
		panel_1.add(btnNewButton_2);
		
		JButton btnEditarProyecto = new JButton("Editar");
		btnEditarProyecto.setEnabled(false);
		btnEditarProyecto.setBounds(414, 44, 61, 21);
		panel_1.add(btnEditarProyecto);
		
		JButton btnEditarEscenario = new JButton("Editar");
		btnEditarEscenario.setEnabled(false);
		btnEditarEscenario.setBounds(414, 105, 61, 21);
		panel_1.add(btnEditarEscenario);
		
		JButton btnEditarCasoDePrueba = new JButton("Editar");
		btnEditarCasoDePrueba.setEnabled(false);
		btnEditarCasoDePrueba.setBounds(414, 173, 61, 21);
		panel_1.add(btnEditarCasoDePrueba);

	}
}
