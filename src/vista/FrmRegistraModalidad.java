package vista;

import java.awt.EventQueue;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDateTime;
import java.util.List;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

import entidad.Deporte;
import entidad.Modalidad;
import model.DeporteModel;
import model.ModalidadModel;
import util.ValidateUtil;

import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class FrmRegistraModalidad extends JFrame implements ActionListener, KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;

	private JTextField txtNombre;
	private JTextField txtNumHombres;
	private JTextField txtNumMujeres;
	private JTextField txtEdadMaxima;
	private JTextField txtEdadMinima;
	private JTextField txtSede;

	private JComboBox<String> cboDeporte;
	private JButton btnRegistrar;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					FrmRegistraModalidad frame = new FrmRegistraModalidad();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public FrmRegistraModalidad() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 650, 600);

		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel lblTitulo = new JLabel("Registro de Modalidad");
		lblTitulo.setFont(new Font("Tahoma", Font.BOLD, 17));
		lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitulo.setBounds(10, 30, 610, 30);
		contentPane.add(lblTitulo);

		JLabel lblNombre = new JLabel("Nombre");
		lblNombre.setBounds(80, 90, 120, 14);
		contentPane.add(lblNombre);

		txtNombre = new JTextField();
		txtNombre.setBounds(260, 87, 220, 20);
		contentPane.add(txtNombre);

		JLabel lblNumH = new JLabel("N° Hombres");
		lblNumH.setBounds(80, 130, 120, 14);
		contentPane.add(lblNumH);

		txtNumHombres = new JTextField();
		txtNumHombres.setBounds(260, 127, 220, 20);
		contentPane.add(txtNumHombres);

		JLabel lblNumM = new JLabel("N° Mujeres");
		lblNumM.setBounds(80, 170, 120, 14);
		contentPane.add(lblNumM);

		txtNumMujeres = new JTextField();
		txtNumMujeres.setBounds(260, 167, 220, 20);
		contentPane.add(txtNumMujeres);

		JLabel lblEdadMax = new JLabel("Edad Máxima");
		lblEdadMax.setBounds(80, 210, 120, 14);
		contentPane.add(lblEdadMax);

		txtEdadMaxima = new JTextField();
		txtEdadMaxima.setBounds(260, 207, 220, 20);
		contentPane.add(txtEdadMaxima);

		JLabel lblEdadMin = new JLabel("Edad Mínima");
		lblEdadMin.setBounds(80, 250, 120, 14);
		contentPane.add(lblEdadMin);

		txtEdadMinima = new JTextField();
		txtEdadMinima.setBounds(260, 247, 220, 20);
		contentPane.add(txtEdadMinima);

		JLabel lblSede = new JLabel("Sede");
		lblSede.setBounds(80, 290, 120, 14);
		contentPane.add(lblSede);

		txtSede = new JTextField();
		txtSede.setBounds(260, 287, 220, 20);
		contentPane.add(txtSede);

		JLabel lblDeporte = new JLabel("Deporte");
		lblDeporte.setBounds(80, 330, 120, 14);
		contentPane.add(lblDeporte);

		cboDeporte = new JComboBox<String>();
		cboDeporte.setBounds(260, 327, 220, 22);
		contentPane.add(cboDeporte);

		btnRegistrar = new JButton("Registrar");
		btnRegistrar.addActionListener(this);
		btnRegistrar.setBounds(200, 400, 200, 25);
		contentPane.add(btnRegistrar);

		cargaDeporte();
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnRegistrar) {
			registrar();
		}
	}

	private void registrar() {

		String nombre = txtNombre.getText();
		String sede = txtSede.getText();
		int index = cboDeporte.getSelectedIndex();

		// VALIDACIONES BÁSICAS
		if (!nombre.matches(ValidateUtil.TEXTO_40)) {
			JOptionPane.showMessageDialog(this, "Nombre inválido");
			return;
		}

		if (index == 0) {
			JOptionPane.showMessageDialog(this, "Seleccione un deporte");
			return;
		}

		int numH, numM, edadMax, edadMin;

		try {
			numH = Integer.parseInt(txtNumHombres.getText());
			numM = Integer.parseInt(txtNumMujeres.getText());
			edadMax = Integer.parseInt(txtEdadMaxima.getText());
			edadMin = Integer.parseInt(txtEdadMinima.getText());
		} catch (Exception e) {
			JOptionPane.showMessageDialog(this, "Ingrese valores numéricos válidos");
			return;
		}

		// OBTENER ID DE DEPORTE
		Deporte objDep = new Deporte();
		objDep.setIdDeporte(
			Integer.parseInt(cboDeporte.getSelectedItem().toString().split(" - ")[0])
		);

		// CREAR OBJETO MODALIDAD
		Modalidad obj = new Modalidad();
		obj.setNombre(nombre);
		obj.setNumHombres(numH);
		obj.setNumMujeres(numM);
		obj.setEdadMaxima(edadMax);
		obj.setEdadMinima(edadMin);
		obj.setSede(sede);
		obj.setEstado(1);
		obj.setFechaRegistro(LocalDateTime.now());
		obj.setFechaActualizacion(LocalDateTime.now());
		obj.setDeporte(objDep);

		// INSERTAR
		ModalidadModel model = new ModalidadModel();
		int res = model.insertaModalidad(obj);

		if (res > 0) {
			JOptionPane.showMessageDialog(this, "Modalidad registrada correctamente");
		} else {
			JOptionPane.showMessageDialog(this, "Error al registrar modalidad");
		}
	}

	private void cargaDeporte() {

		DeporteModel model = new DeporteModel();
		List<Deporte> lista = model.ListaTodos();

		DefaultComboBoxModel<String> cboModel = new DefaultComboBoxModel<>();
		cboModel.addElement("[ Seleccione ]");

		for (Deporte d : lista) {
			cboModel.addElement(d.getIdDeporte() + " - " + d.getNombre());
		}

		cboDeporte.setModel(cboModel);
	}

	@Override
	public void keyTyped(KeyEvent e) {}

	@Override
	public void keyPressed(KeyEvent e) {}

	@Override
	public void keyReleased(KeyEvent e) {}
}