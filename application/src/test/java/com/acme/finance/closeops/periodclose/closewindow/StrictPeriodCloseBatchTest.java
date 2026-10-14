package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictPeriodCloseBatchTest {
    @Test
    void startsInPlanned() {
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("code-604", "name-941");
        assertEquals(StrictPeriodCloseBatchStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("code-604", "name-941");
        try {
            item.moveTo(StrictPeriodCloseBatchStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictPeriodCloseBatchStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("code-604", "name-941");
        item.setStatus(StrictPeriodCloseBatchStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictPeriodCloseBatchStatus.PLANNED), "move");
    }
}
