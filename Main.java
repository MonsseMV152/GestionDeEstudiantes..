void main(){
    GestionEstudiantes gestion = new GestionEstudiantes();
        Estudiante alumno1 =
                new Estudiante(
                        "Monsserrat Martinez",
                        "103444",
                        "Ing. Desarrollo de Software"
                );
        Estudiante alumno2 =
                new Estudiante(
                        "Anna Campos",
                        "104376",
                        "Ing. Mecatronica"
                );
        gestion.agregarEstudiante(alumno1);
        gestion.agregarEstudiante(alumno2);

        gestion.mostrarTodo();
    }
