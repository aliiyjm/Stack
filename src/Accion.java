public class Accion {
    private int id;
    private String descripcion;

    public Accion(int id, String descripcion)
    {
        this.id = id;
        this.descripcion = descripcion;
    }

    public String toString()
    {
        return "Accion (id=" + id + " descripcion =" + descripcion + ")";
    }

}
