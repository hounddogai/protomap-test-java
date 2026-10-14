package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundRecordTest {
    @Test
    void startsInIdle() {
        FundRecord item = FundRecords.newFundRecord("code-675", "title-731");
        assertEquals(FundRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDraining() {
        FundRecord item = FundRecords.newFundRecord("code-675", "title-731");
        try {
            item.moveTo(FundRecordStatus.DRAINING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundRecordStatus.DRAINING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        FundRecord item = FundRecords.newFundRecord("code-675", "title-731");
        item.setStatus(FundRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundRecordStatus.IDLE), "move");
    }
}
