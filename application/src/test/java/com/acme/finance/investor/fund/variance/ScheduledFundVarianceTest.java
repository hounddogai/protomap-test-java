package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFundVarianceTest {
    @Test
    void startsInPlanned() {
        ScheduledFundVariance item = ScheduledFundVariances.newScheduledFundVariance("code-852", "title-642");
        assertEquals(ScheduledFundVarianceStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        ScheduledFundVariance item = ScheduledFundVariances.newScheduledFundVariance("code-852", "title-642");
        try {
            item.moveTo(ScheduledFundVarianceStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledFundVarianceStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScheduledFundVariance item = ScheduledFundVariances.newScheduledFundVariance("code-852", "title-642");
        item.setStatus(ScheduledFundVarianceStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledFundVarianceStatus.PLANNED), "move");
    }
}
