package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundThresholdTest {
    @Test
    void startsInIdle() {
        FundThreshold item = FundThresholds.newFundThreshold("code-456", "title-638");
        assertEquals(FundThresholdStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        FundThreshold item = FundThresholds.newFundThreshold("code-456", "title-638");
        try {
            item.moveTo(FundThresholdStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundThresholdStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FundThreshold item = FundThresholds.newFundThreshold("code-456", "title-638");
        item.setStatus(FundThresholdStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundThresholdStatus.IDLE), "move");
    }
}
