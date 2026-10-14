package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundBaselineTest {
    @Test
    void startsInIdle() {
        FundBaseline item = FundBaselines.newFundBaseline("code-542", "name-648");
        assertEquals(FundBaselineStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FundBaseline item = FundBaselines.newFundBaseline("code-542", "name-648");
        try {
            item.moveTo(FundBaselineStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundBaselineStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FundBaseline item = FundBaselines.newFundBaseline("code-542", "name-648");
        item.setStatus(FundBaselineStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundBaselineStatus.IDLE), "move");
    }
}
