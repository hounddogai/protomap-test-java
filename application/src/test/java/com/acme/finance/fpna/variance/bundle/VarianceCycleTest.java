package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceCycleTest {
    @Test
    void startsInCreated() {
        VarianceCycle item = VarianceCycles.newVarianceCycle("code-825", "title-182");
        assertEquals(VarianceCycleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        VarianceCycle item = VarianceCycles.newVarianceCycle("code-825", "title-182");
        try {
            item.moveTo(VarianceCycleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VarianceCycleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        VarianceCycle item = VarianceCycles.newVarianceCycle("code-825", "title-182");
        item.setStatus(VarianceCycleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VarianceCycleStatus.CREATED), "move");
    }
}
