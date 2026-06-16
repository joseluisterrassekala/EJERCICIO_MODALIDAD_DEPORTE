package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import entidad.Modalidad;
import util.MySqlDBConexion;

public class ModalidadModel {

	public int insertaModalidad(Modalidad obj) {
        int salida = -1;
		Connection conn = null;
		PreparedStatement pstm = null;
		try {
			//1 Crear conexion
			conn = MySqlDBConexion.getConexion();
			
			//2 Crear sentencia SQL
			String sql = "INSERT INTO modalidad "
					+ "(nombre, numHombres, numMujeres, edadMaxima, edadMinima, sede, idDeporte, estado, fechaRegistro, fechaActualizacion) "
					+ "VALUES (?,?,?,?,?,?,?,?,?,?)";
			
			pstm = conn.prepareStatement(sql);
			
			pstm.setString(1, obj.getNombre());
			pstm.setInt(2, obj.getNumHombres());
			pstm.setInt(3, obj.getNumMujeres());
			pstm.setInt(4, obj.getEdadMaxima());
			pstm.setInt(5, obj.getEdadMinima());
			pstm.setString(6, obj.getSede());
			pstm.setInt(7, obj.getDeporte().getIdDeporte());
			pstm.setInt(8, obj.getEstado());
			pstm.setTimestamp(9, java.sql.Timestamp.valueOf(obj.getFechaRegistro()));
			pstm.setTimestamp(10, java.sql.Timestamp.valueOf(obj.getFechaActualizacion()));
			
			//3 Ejecutar sentencia SQL
			salida = pstm.executeUpdate();
			
		}catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (pstm != null)
					pstm.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
        
        return salida;
	}
	
	
	public boolean existeModalidadPorNombre(String nombre) {
		boolean existe = false;
		Connection conn = null;
		PreparedStatement pstm = null;
		ResultSet rs = null;
		try {
			//1 Crear conexion
			conn = util.MySqlDBConexion.getConexion();
			
			//2 Crear sentencia SQL
			String sql = "SELECT count(*) FROM modalidad WHERE nombre = ?";
			pstm = conn.prepareStatement(sql);
			pstm.setString(1, nombre);
			
			//3 Ejecutar sentencia SQL
			rs = pstm.executeQuery();
			if (rs.next()) {
				existe = rs.getInt(1) > 0;
			}
		}catch (Exception e) {
			e.printStackTrace();
		} finally {
			try {
				if (rs != null)
					rs.close();
				if (pstm != null)
					pstm.close();
				if (conn != null)
					conn.close();
			} catch (Exception e2) {
				e2.printStackTrace();
			}
		}
        return existe;
	}
}