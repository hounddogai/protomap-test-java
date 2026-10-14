package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseBatchTest {
    @Test
    void startsInProposed() {
        PeriodCloseBatch item = PeriodCloseBatches.newPeriodCloseBatch("code-400", "name-164");
        assertEquals(PeriodCloseBatchStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PeriodCloseBatch item = PeriodCloseBatches.newPeriodCloseBatch("code-400", "name-164");
        try {
            item.moveTo(PeriodCloseBatchStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseBatchStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PeriodCloseBatch item = PeriodCloseBatches.newPeriodCloseBatch("code-400", "name-164");
        item.setStatus(PeriodCloseBatchStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseBatchStatus.PROPOSED), "move");
    }
}
