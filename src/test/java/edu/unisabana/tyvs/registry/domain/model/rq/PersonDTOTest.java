package edu.unisabana.tyvs.registry.domain.model.rq;

import org.junit.Test;
import static org.junit.Assert.*;

public class PersonDTOTest {

    @Test
    public void shouldSetAndGetPropertiesCorrectly() {
        // Arrange: Se usa el constructor vacío
        PersonDTO dto = new PersonDTO();

        // Act: Usando todos los setters
        dto.setName("Lucia");
        dto.setId(500);
        dto.setAge(28);
        dto.setGender("FEMALE");
        dto.setAlive(true);

        // Assert: Usando  todos los getters para verificar
        assertEquals("Lucia", dto.getName());
        assertEquals(500, dto.getId());
        assertEquals(28, dto.getAge());
        assertEquals("FEMALE", dto.getGender());
        assertTrue(dto.isAlive());
    }

    @Test
    public void shouldConstructWithParametersCorrectly() {
        // Act: Se invóca el constructor con parámetros
        PersonDTO dto = new PersonDTO("Carlos", 600, 35, "MALE", true);

        // Assert: Verificamos que los campos se hayan asignado correctamente desde el constructor
        assertEquals("Carlos", dto.getName());
        assertEquals(600, dto.getId());
        assertEquals(35, dto.getAge());
        assertEquals("MALE", dto.getGender());
        assertTrue(dto.isAlive());
    }
}