package uml.classes;
import java.util.ArrayList;
import uml.enumerations.Modalidad;

public class ProgramaAcademico {
    private String codigo;
    private String nombre;
    private String titulo;
    private String duracion;
    private String creditos;
    private Modalidad modalidad;

    ArrayList<Curso> listarCursos(){
        return new ArrayList<Curso>();
    };
}
