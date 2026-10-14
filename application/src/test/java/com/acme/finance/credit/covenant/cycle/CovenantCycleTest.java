package com.acme.finance.credit.covenant.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantCycleTest {
    @Test
    void startsInRequested() {
        CovenantCycle item = CovenantCycles.newCovenantCycle("code-740", "label-266");
        assertEquals(CovenantCycleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        CovenantCycle item = CovenantCycles.newCovenantCycle("code-740", "label-266");
        try {
            item.moveTo(CovenantCycleStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantCycleStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CovenantCycle item = CovenantCycles.newCovenantCycle("code-740", "label-266");
        item.setStatus(CovenantCycleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantCycleStatus.REQUESTED), "move");
    }
}
