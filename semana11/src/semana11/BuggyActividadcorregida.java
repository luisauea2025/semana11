package semana11;
import java.util.*;

public class BuggyActividadcorregida{

    public static void main(String[] args) {

        // LISTA de nombres

        List<String> nombres = new ArrayList<>();

        nombres.add("Ana"); //Indice 0

        nombres.add("Luis");//Índice 1

        nombres.add("Ana"); //Indice 2



        // Error corregido: índice fuera de rango. El último indice es el número 2. 

        System.out.println("Elemento en posición 2: " + nombres.get(2));



        // Error: comparación de cadenas con = en lugar de equals

        String buscado = new String("Ana");

        if (buscado.equals("Ana")) {

        	System.out.println("Encontrado: 'Ana' es igual a 'Ana'.");
        }

     // --- MAPA de teléfonos ---
        Map<String, String> telefonos = new HashMap<>();
        telefonos.put("Ana", "0991111111");
        telefonos.put("Luis", "0992222222");
        // Nota: Un 'put' con una clave existente sobrescribe el valor.
        telefonos.put("Ana", "0993333333");

        // Error corregido: Se valida si la clave existe para evitar un NullPointerException.
        String telefonoBea = telefonos.get("Bea");
        if (telefonoBea != null) {
            System.out.println("Teléfono de Bea: " + telefonoBea);
        } else {
            System.out.println("Bea: La clave no existe en el mapa.");
        }



     // --- SET de inscritos ---
        Set<Alumno> inscritos = new HashSet<>();
        inscritos.add(new Alumno(1, "Ana"));
        inscritos.add(new Alumno(2, "Luis"));
        inscritos.add(new Alumno(1, "Ana")); // Este duplicado lógico ahora será ignorado.

        System.out.println("Tamaño del Set (ahora es 2): " + inscritos.size());
        System.out.println(inscritos);
    }
}

// --- Clase Alumno corregida para funcionar con Set ---
// Se sobreescriben los métodos equals() y hashCode() para definir
// la unicidad lógica de los objetos.
class Alumno {
    int id;
    String nombre;

    Alumno(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Alumno{id=" + id + ", nombre='" + nombre + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Alumno alumno = (Alumno) o;
        return id == alumno.id && Objects.equals(nombre, alumno.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, nombre);
    }
}


