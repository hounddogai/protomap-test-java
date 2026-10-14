package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantThresholdTest {
    @Test
    void startsInPlanned() {
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("code-114", "label-467");
        assertEquals(CovenantThresholdStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("code-114", "label-467");
        try {
            item.moveTo(CovenantThresholdStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantThresholdStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CovenantThreshold item = CovenantThresholds.newCovenantThreshold("code-114", "label-467");
        item.setStatus(CovenantThresholdStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantThresholdStatus.PLANNED), "move");
    }
}
