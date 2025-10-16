package Modelo;

public class Materia {
    private int id_materia;
    private String nombre_materia;
    private int anio_materia;
    private boolean estado_materia;

    public Materia() {}

    public Materia(int id_materia, String nombre_materia, int anio_materia, boolean estado_materia) {
        this.id_materia = id_materia;
        this.nombre_materia = nombre_materia;
        this.anio_materia = anio_materia;
        this.estado_materia = estado_materia;
    }

    // Constructor sin atributo id_materia:
    public Materia(String nombre_materia, int anio_materia, boolean estado_materia) {
        this.nombre_materia = nombre_materia;
        this.anio_materia = anio_materia;
        this.estado_materia = estado_materia;
    }

    public int getId_materia() {
        return id_materia;
    }

    public void setId_materia(int id_materia) {
        this.id_materia = id_materia;
    }

    public String getNombre_materia() {
        return nombre_materia;
    }

    public void setNombre_materia(String nombre_materia) {
        this.nombre_materia = nombre_materia;
    }

    public int getAnio_materia() {
        return anio_materia;
    }

    public void setAnio_materia(int anio_materia) {
        this.anio_materia = anio_materia;
    }

    public boolean getEstado_materia() {
        return estado_materia;
    }

    public void setEstado_materia(boolean estado_materia) {
        this.estado_materia = estado_materia;
    }   

    @Override
    public String toString() {
        return "Materia{" +
                "id_materia=" + id_materia +
                ", nombre_materia='" + nombre_materia + '\'' +
                ", anio_materia=" + anio_materia +
                ", estado_materia=" + estado_materia +
                '}';
    }
}
