package Persistencia;

import Modelo.Materia;
import Modelo.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import Modelo.Conexion;

public class MateriaData {
    private Connection conect = null;

    public MateriaData() {
        conect = Conexion.getConexion();
    }

    public void guardarMateria(Materia materia) {
        String sql = "INSERT INTO materia (nombre_materia, anio_materia, estado_materia) "
                + "VALUES(?, ?, ?)";
        try {
            PreparedStatement ps = conect.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            
            ps.setString(1, materia.getNombre_materia());
            ps.setInt(2, materia.getAnio_materia());
            ps.setBoolean(3, materia.getEstado_materia());
            
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            
            if (rs.next()) {
                materia.setId_materia(rs.getInt("id_materia"));
                JOptionPane.showMessageDialog(null, "Materia agregada exitosamente con id: " + materia.getId_materia());
            }

            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Materia: " + ex.getMessage());
        }
    }

    public void modificarMateria(Materia materia) {
        String sql = "UPDATE materia SET nombre_materia = ?, anio_materia = ? "
                + "WHERE id_materia = ?";
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            
            ps.setString(1, materia.getNombre_materia());
            ps.setInt(2, materia.getAnio_materia());
            ps.setInt(3, materia.getId_materia());
            
            int exito = ps.executeUpdate();
            
            if (exito == 1) {
                JOptionPane.showMessageDialog(null, "Materia modificada exitosamente");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la materia con ID: " + materia.getId_materia());
            }
            ps.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Materia: " + ex.getMessage());
        }
    }

    public void eliminarMateria(int id_materia) {
        String sql = "UPDATE materia SET estado_materia = 0 WHERE id_materia = ?";
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ps.setInt(1, id_materia);
            int exito = ps.executeUpdate();
            if (exito == 1) {
                JOptionPane.showMessageDialog(null, "Materia eliminada exitosamente");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró la materia con ID: " + id_materia);
            }
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Materia: " + e.getMessage());
        }    
    }

    public Materia buscarMateriaPorId(int id_materia) {
        // 1) Crear el string sql y la variable auxiliar
        String sql = "SELECT * FROM materia WHERE id_materia = ? AND estado_materia = 1";
        Materia currentMateria = null;

        // 2) Crear el try catch donde vamos a intentar conectarnos a la base de datos
        // usando parsedStatement (para enviar) y ResultSet (para recibir)
        try {
            // creamos el preparedStatement
            PreparedStatement ps = conect.prepareStatement(sql);
            // seteamos parametros que hayamos dejado como "?" en el string sql
            ps.setInt(1, id_materia);
            // ejecutamos el query y recibimos el resultado en un ResultSet
            ResultSet rs = ps.executeQuery();
            // 3) Si recibimos algo, lo guardamos en la variable auxiliar y la retornamos
            if (rs.next()) {
                currentMateria = new Materia();
                currentMateria.setId_materia(id_materia);
                currentMateria.setNombre_materia(rs.getString("nombre_materia"));
                currentMateria.setAnio_materia(rs.getInt("anio_materia"));
                currentMateria.setEstado_materia(true);
            } else {
                // si no recibimos nada, mostramos un mensaje
                JOptionPane.showMessageDialog(null, "No se encontró la materia con ID: " + id_materia);
            }
            ps.close();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Materias: " + e.getMessage());
        }
        // 4 si tenemos errores los atrapamos en el catch

        return currentMateria;
    }

    public List<Materia> obtenerMaterias() {
        // 1)
        String sql = "SELECT * FROM materia WHERE estado_materia = 1";
        List<Materia> currentMaterias = new ArrayList<Materia>();

        // 2)
        try {
            PreparedStatement ps = conect.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                Materia current = new Materia();
                current.setId_materia(rs.getInt("id_materia"));
                current.setNombre_materia(rs.getString("nombre_materia"));
                current.setAnio_materia(rs.getInt("anio_materia"));
                current.setEstado_materia(true);

                currentMaterias.add(current);
            }
            ps.close();

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Error al acceder a la Tabla Materias: " + e.getMessage());
        }

        return currentMaterias;
    }

}
