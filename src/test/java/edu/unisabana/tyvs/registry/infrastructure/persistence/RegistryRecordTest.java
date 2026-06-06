package edu.unisabana.tyvs.registry.infrastructure.persistence;

import org.junit.Test;
import static org.junit.Assert.*;

public class RegistryRecordTest {

    @Test
    public void shouldGetPropertiesCorrectly() {
        // Arrange
        RegistryRecord record = new RegistryRecord(123, "Andres", 25, true);

        // Act & Assert
        assertEquals(123, record.getId());
        assertEquals("Andres", record.getName());
        assertEquals(25, record.getAge());
        assertTrue(record.isAlive());
    }
}