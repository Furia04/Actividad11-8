package domain.dto;

import domain.exceptions.NombreInvalidoException;

public record UsuarioDTORecord(String nombre, int edad) {
    public UsuarioDTORecord {
        if (nombre == null || nombre.isBlank() || nombre.length() < 3)
            throw new NombreInvalidoException("El nombre ingresado debe tener minimo tres caracteres");
        if (edad < 18) {
            throw new IllegalArgumentException("La edad debe ser mayor a 18");
        }
    }

}
