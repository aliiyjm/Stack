import java.util.Stack;

public class Main {
    public static void main(String[] args) throws Exception
    {
        Stack<Accion> acciones = new Stack<>();

            acciones.push(new Accion(1, "Escribe el titulo"));
            acciones.push(new Accion(2, "Escribe el parrafo"));
            acciones.push(new Accion(3, "Borra el parrafo"));
            System.out.println("Acciones en el stack:");

        for (Accion a : acciones)
        {
            System.out.println(a);
        }
            Accion deshecha = acciones.pop();
            System.out.println("Ultima accion: " + deshecha);
            Accion siguienteDeshacer = acciones.peek();
            System.out.println("Siguiente accion: " + siguienteDeshacer);

            System.out.println("Restantes:");

        for (Accion a : acciones)
        {
            System.out.println(a);

        }
    }
}