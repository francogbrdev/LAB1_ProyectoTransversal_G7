package Persistencia;

import Modelo.Inscripcion;
import Modelo.Conexion;
import java.sql.*;

public class InscripcionData {
    private Connection conect = null;

    public InscripcionData() {
        conect = Conexion.getConexion();
    }


}
