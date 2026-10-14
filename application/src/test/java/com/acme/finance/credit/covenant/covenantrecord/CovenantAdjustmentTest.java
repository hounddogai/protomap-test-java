package com.acme.finance.credit.covenant.covenantrecord;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantAdjustmentTest {
    @Test
    void startsInNew() {
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("code-974", "name-975");
        assertEquals(CovenantAdjustmentStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("code-974", "name-975");
        try {
            item.moveTo(CovenantAdjustmentStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantAdjustmentStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CovenantAdjustment item = CovenantAdjustments.newCovenantAdjustment("code-974", "name-975");
        item.setStatus(CovenantAdjustmentStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantAdjustmentStatus.NEW), "move");
    }
}
