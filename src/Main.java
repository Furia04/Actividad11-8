import domain.dto.UsuarioDTOClasico;
import domain.dto.UsuarioDTORecord;
import domain.exceptions.NombreInvalidoException;

/* Objetivo: Comprender visual y funcionalmente la diferencia entre una Clase Tradicional y un Record nativo de Java 21 al momento de crear Objetos de Transferencia de Datos (DTOs). Integrarán validaciones defensivas, manejo de excepciones (try-catch-finally) y la creación de una excepción personalizada de negocio.

Consigna para los alumnos:

Paso 1: La Regla de Negocio (Excepción Personalizada)

Creen una clase llamada NombreInvalidoException que herede de RuntimeException.

Generen el constructor que reciba un String mensaje y se lo pase al constructor de la superclase (super(mensaje)).

Paso 2: La "Vieja Escuela" (Clase Tradicional)

Creen una clase llamada UsuarioDTOClasico.

Declaren dos atributos private final: un String nombre y un int edad.

Creen el constructor. Adentro, apliquen estas validaciones defensivas antes de asignar las variables:

Si el nombre es nulo, está en blanco o tiene menos de 3 caracteres, lancen su nueva NombreInvalidoException.

Si la edad es menor a 18, lancen la excepción estándar IllegalArgumentException.

Generen los métodos getters y el método toString() (notarán la cantidad de código repetitivo necesario).

Paso 3: La "Nueva Escuela" (Java 21 Record)

Creen un record llamado UsuarioDTORecord(String nombre, int edad).

Utilicen la sintaxis del constructor compacto para agregar exactamente las mismas validaciones del Paso 2 (lanzando NombreInvalidoException e IllegalArgumentException).

Observen la diferencia abismal de líneas de código respecto a la clase tradicional.

        Paso 4: El Campo de Pruebas (Main)

En su clase Main, simulen datos de entrada creando variables: String inputNombre = "Al"; y String inputEdad = "20";.

Abran un bloque try. Adentro:

Conviertan inputEdad a entero usando Integer.parseInt().

Instancien el UsuarioDTOClasico y muéstrenlo en consola.

Instancien el UsuarioDTORecord y muéstrenlo en consola.

Agreguen los bloques catch respetando la jerarquía para atrapar: NumberFormatException, su personalizada NombreInvalidoException, y la genérica IllegalArgumentException.

Agreguen el bloque finally para imprimir un mensaje simulando el cierre de conexión al servidor.

¡El Desafío! Jueguen rompiendo los datos de entrada (nombres cortos, letras en la edad, menores de edad) para ver cómo reaccionan ambos DTOs y qué catch se activa.

*/
public class Main {
    public static void main(String[] args) {
        String inputNombre = "al";
        String inputEdad = "20";
        try {
            int edad = Integer.parseInt(inputEdad);

            UsuarioDTOClasico usuarioclasico = new UsuarioDTOClasico(inputNombre, edad);

            System.out.println(usuarioclasico);

            UsuarioDTORecord usuariorecord = new UsuarioDTORecord(inputNombre,edad);

            System.out.println(usuariorecord);
        } catch (NumberFormatException e) {
            System.out.println("Error en el formato de la edad" + e.getMessage());

        } catch (NombreInvalidoException e) {
            System.out.println("Nombre invalido" + e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println("Argumento Invalido" + e.getMessage());
        } finally {
            System.out.println("Cerrando Sesion del Servidor...");
        }
    }


}
