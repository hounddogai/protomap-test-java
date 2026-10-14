package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantMappingTest {
    @Test
    void startsInNew() {
        CovenantMapping item = CovenantMappings.newCovenantMapping("code-402", "title-633");
        assertEquals(CovenantMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CovenantMapping item = CovenantMappings.newCovenantMapping("code-402", "title-633");
        try {
            item.moveTo(CovenantMappingStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantMappingStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CovenantMapping item = CovenantMappings.newCovenantMapping("code-402", "title-633");
        item.setStatus(CovenantMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantMappingStatus.NEW), "move");
    }
}
