package Modelo;

public class Inscripcion {
    private int id_inscripcion;
    private int idAlumno;
    private int idMateria;
    private float nota;

    public Inscripcion() {
    }

    public Inscripcion(int id_inscripcion, int idAlumno, int idMateria, float nota) {
        this.id_inscripcion = id_inscripcion;
        this.idAlumno = idAlumno;
        this.idMateria = idMateria;
        this.nota = nota;
    }

    public Inscripcion(int idAlumno, int idMateria, float nota) {
        this.idAlumno = idAlumno;
        this.idMateria = idMateria;
        this.nota = nota;
    }

    public int getId_inscripcion() {
        return id_inscripcion;
    }

    public void setId_inscripcion(int id_inscripcion) {
        this.id_inscripcion = id_inscripcion;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
    }

    public int getIdMateria() {
        return idMateria;
    }

    public void setIdMateria(int idMateria) {
        this.idMateria = idMateria;
    }

    public float getNota() {
        return nota;
    }

    public void setNota(float nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Inscripcion{" +
                "id_inscripcion=" + id_inscripcion +
                ", idAlumno=" + idAlumno +
                ", idMateria=" + idMateria +
                ", nota=" + nota +
                '}';
    }
}