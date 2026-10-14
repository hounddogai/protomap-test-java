package com.acme.finance.kit.ids;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class IdsTest {
    @Test
    void padsSequenceNumbers() {
        assertEquals("INV-000042", Ids.newId("inv", 42), "id");
        assertTrue(Ids.isReference("INV-000042", "inv"), "reference");
    }
}
