package domain.dto;

import domain.exceptions.NombreInvalidoException;

public class UsuarioDTOClasico {
    private final String nombre;
    private final int edad;

    public UsuarioDTOClasico(String nombre, int edad) {
        if (nombre == null || nombre.isBlank() || nombre.length() < 3) {
            throw new NombreInvalidoException("El Nombre debe tener al menos 3 caracteres");
        }

        if (edad < 18){
            throw new IllegalArgumentException("La edad debe ser mayor a 18");
        }

        this.nombre = nombre;
        this.edad = edad;
    }

    public String getNombre(){
        return nombre;
    }

    public int getEdad(){
        return edad;
    }

    @Override
    public String toString() {
        return "|UsuarioDTOClasico|" + "Nombre:" + nombre + "\nEdad:" + edad;
    }
}

