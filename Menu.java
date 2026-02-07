import java.util.Scanner;

public class Menu {

    private Scanner scanner;
    private EstudianteService service;

    public Menu() {
        scanner = new Scanner(System.in);
        service = new EstudianteService();
    }

    public void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n📘 REGISTRO DE ESTUDIANTES");
            System.out.println("1. Registrar estudiante");
            System.out.println("2. Buscar estudiante por ID");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1:
                    registrarEstudiante();
                    break;
                case 2:
                    buscarEstudiante();
                    break;
                case 3:
                    System.out.println("👋 Hasta luego");
                    break;
                default:
                    System.out.println("❌ Opción inválida");
            }

        } while (opcion != 3);
    }

    private void registrarEstudiante() {
        System.out.print("Ingrese nombre del estudiante: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese nota (0 - 5): ");
        double nota = scanner.nextDouble();

        service.registrarEstudiante(nombre, nota);
    }

    private void buscarEstudiante() {
        System.out.print("Ingrese el ID del estudiante: ");
        int id = scanner.nextInt();

        Estudiante estudiante = service.buscarEstudiantePorId(id);

        if (estudiante == null) {
            System.out.println("❌ Estudiante no encontrado.");
        } else {
            System.out.println("📄 Información del estudiante:");
            System.out.println("ID: " + estudiante.getId());
            System.out.println("Nombre: " + estudiante.getNombre());
            System.out.println("Nota: " + estudiante.getNota());
        }
    }
}


