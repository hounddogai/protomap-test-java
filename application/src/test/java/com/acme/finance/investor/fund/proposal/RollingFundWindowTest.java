package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFundWindowTest {
    @Test
    void startsInRequested() {
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("code-92", "name-608");
        assertEquals(RollingFundWindowStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("code-92", "name-608");
        try {
            item.moveTo(RollingFundWindowStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFundWindowStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("code-92", "name-608");
        item.setStatus(RollingFundWindowStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFundWindowStatus.REQUESTED), "move");
    }
}
