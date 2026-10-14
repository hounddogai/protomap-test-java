package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundWindowTest {
    @Test
    void startsInRequested() {
        FundWindow item = FundWindows.newFundWindow("code-485", "label-666");
        assertEquals(FundWindowStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        FundWindow item = FundWindows.newFundWindow("code-485", "label-666");
        try {
            item.moveTo(FundWindowStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundWindowStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FundWindow item = FundWindows.newFundWindow("code-485", "label-666");
        item.setStatus(FundWindowStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundWindowStatus.REQUESTED), "move");
    }
}
