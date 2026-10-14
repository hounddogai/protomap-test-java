package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBudgetTest {
    @Test
    void startsInIdle() {
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("code-269", "name-938");
        assertEquals(RemeasurementBudgetStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("code-269", "name-938");
        try {
            item.moveTo(RemeasurementBudgetStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RemeasurementBudgetStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("code-269", "name-938");
        item.setStatus(RemeasurementBudgetStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RemeasurementBudgetStatus.IDLE), "move");
    }
}
