import java.util.ArrayList;

public class GestionEstudiantes {

    private ArrayList<Estudiante> estudiantes;
    public GestionEstudiantes(){
        estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public void mostrarTodo() {
        for (Estudiante estudiante : estudiantes) {
            estudiante.mostrarDatos();
            estudiante.estudiar();

            System.out.println("______________");
        }
    }
    }
