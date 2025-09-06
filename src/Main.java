import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Alumno a1 = new Alumno("lean", 7);
        Alumno a2 = new Alumno("Lu", 8);
        Alumno a3 = new Alumno("aixa", 9);

        ArrayList<Alumno> alumnos = new ArrayList<>();

        alumnos.add(a1);
        alumnos.add(a2);
        alumnos.add(a3);

        for (Alumno a : alumnos) {
            System.out.println(a);
        }
    }
}