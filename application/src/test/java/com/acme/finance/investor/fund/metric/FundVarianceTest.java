package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundVarianceTest {
    @Test
    void startsInNew() {
        FundVariance item = FundVariances.newFundVariance("code-312", "name-964");
        assertEquals(FundVarianceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        FundVariance item = FundVariances.newFundVariance("code-312", "name-964");
        try {
            item.moveTo(FundVarianceStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundVarianceStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FundVariance item = FundVariances.newFundVariance("code-312", "name-964");
        item.setStatus(FundVarianceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundVarianceStatus.NEW), "move");
    }
}
