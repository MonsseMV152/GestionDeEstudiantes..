public class Estudiante {

    private String nombre;
    private String matricula;
    private String carrera;

    public Estudiante(String nombre,String matricula, String carrera){
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    public void mostrarDatos() {
        System.out.println("nombre: " + nombre);
        System.out.println("matricula: " + matricula);
        System.out.println("carrera: " + carrera);
    }

    public void estudiar() {
        System.out.println(nombre + " está estudiando");
    }
}
