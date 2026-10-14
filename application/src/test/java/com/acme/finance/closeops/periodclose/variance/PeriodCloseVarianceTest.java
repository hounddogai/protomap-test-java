package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseVarianceTest {
    @Test
    void startsInPlanned() {
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("code-397", "title-756");
        assertEquals(PeriodCloseVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("code-397", "title-756");
        try {
            item.moveTo(PeriodCloseVarianceStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PeriodCloseVarianceStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("code-397", "title-756");
        item.setStatus(PeriodCloseVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PeriodCloseVarianceStatus.PLANNED), "move");
    }
}
