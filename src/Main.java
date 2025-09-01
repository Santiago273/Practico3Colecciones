import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        Map<String, Curso> cursos = new HashMap<>();

        Curso c1 = new Curso("Laboratorio", "Espejo");
        Curso c2 = new Curso("Programacion", "Chiroli");
        Curso c3 = new Curso("Metodologia", "Marcos");

        cursos.put("Laboratorio", c1);
        cursos.put("Programacion", c2);
        cursos.put("Metodologia", c3);

        //ACCEDIENDO AL CURSO POR CLAVE

        System.out.println("Accediendo a un curso");
        Curso cursoRecuperado = cursos.get("Programacion");
        System.out.println("Informacion del curso: "+ cursoRecuperado);

        // RECORRIENDO EL MAP CON EntrySet

        System.out.println("\nListado de cursos");
        for (Map.Entry<String, Curso>entry:cursos.entrySet()) {
            String clave = entry.getKey();
            Curso valor = entry.getValue();
            System.out.println(clave +": "+ valor);
        }
    }
}
