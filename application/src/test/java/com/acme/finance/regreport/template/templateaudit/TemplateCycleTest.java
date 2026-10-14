package com.acme.finance.regreport.template.templateaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateCycleTest {
    @Test
    void startsInCreated() {
        TemplateCycle item = TemplateCycles.newTemplateCycle("code-759", "title-607");
        assertEquals(TemplateCycleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TemplateCycle item = TemplateCycles.newTemplateCycle("code-759", "title-607");
        try {
            item.moveTo(TemplateCycleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateCycleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TemplateCycle item = TemplateCycles.newTemplateCycle("code-759", "title-607");
        item.setStatus(TemplateCycleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateCycleStatus.CREATED), "move");
    }
}
