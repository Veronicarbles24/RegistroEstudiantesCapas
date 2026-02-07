import java.util.ArrayList;
import java.util.List;

public class EstudianteRepository {

    private List<Estudiante> estudiantes = new ArrayList<>();

    public void guardar(Estudiante estudiante) {
        estudiantes.add(estudiante);
    }

    public Estudiante buscarPorId(int id) {
        for (Estudiante e : estudiantes) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public int cantidadEstudiantes() {
        return estudiantes.size();
    }
}
