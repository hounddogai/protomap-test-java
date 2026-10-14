package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachAssignmentTest {
    @Test
    void startsInIdle() {
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("code-542", "name-568");
        assertEquals(LimitBreachAssignmentStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("code-542", "name-568");
        try {
            item.moveTo(LimitBreachAssignmentStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LimitBreachAssignmentStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("code-542", "name-568");
        item.setStatus(LimitBreachAssignmentStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LimitBreachAssignmentStatus.IDLE), "move");
    }
}
