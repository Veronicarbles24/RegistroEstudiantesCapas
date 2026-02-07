public class EstudianteService {

    private EstudianteRepository repositorio;
    private int contadorId = 1;

    public EstudianteService() {
        repositorio = new EstudianteRepository();
    }

    public void registrarEstudiante(String nombre, double nota) {
        if (!validarDatos(nombre, nota)) {
            System.out.println("❌ Datos inválidos. Intente nuevamente.");
            return;
        }

        int id = generarId();
        Estudiante estudiante = new Estudiante(id, nombre, nota);
        repositorio.guardar(estudiante);

        System.out.println("✅ Estudiante registrado correctamente.");
        System.out.println("ID asignado: " + id);
    }

    public Estudiante buscarEstudiantePorId(int id) {
        return repositorio.buscarPorId(id);
    }

    private boolean validarDatos(String nombre, double nota) {
        return nombre != null && !nombre.isEmpty() && nota >= 0 && nota <= 5;
    }

    private int generarId() {
        return contadorId++;
    }
}

