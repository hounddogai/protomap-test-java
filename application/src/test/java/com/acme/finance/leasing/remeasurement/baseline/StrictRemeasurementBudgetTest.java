package com.acme.finance.leasing.remeasurement.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictRemeasurementBudgetTest {
    @Test
    void startsInNew() {
        StrictRemeasurementBudget item = StrictRemeasurementBudgets.newStrictRemeasurementBudget("code-602", "name-325");
        assertEquals(StrictRemeasurementBudgetStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        StrictRemeasurementBudget item = StrictRemeasurementBudgets.newStrictRemeasurementBudget("code-602", "name-325");
        try {
            item.moveTo(StrictRemeasurementBudgetStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictRemeasurementBudgetStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        StrictRemeasurementBudget item = StrictRemeasurementBudgets.newStrictRemeasurementBudget("code-602", "name-325");
        item.setStatus(StrictRemeasurementBudgetStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictRemeasurementBudgetStatus.NEW), "move");
    }
}
