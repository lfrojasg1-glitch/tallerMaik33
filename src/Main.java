public class Main {
    public static void main(String[] args) {
        Estudiante Luisa = new Estudiante("Luisa", 25, "segundo");
        System.out.println("Estudiante: " + Luisa.getNombre() + ", Edad: " + Luisa.getEdad() + ", Grado: " + Luisa.getGrado());

        Profesor Alejo = new Profesor("Alejo", 22, 4500000);
        System.out.println("Profesor: " + Alejo.getNombre() + ", Edad: " + Alejo.getEdad() + ", Salario: " + Alejo.getSalario());
    }
}