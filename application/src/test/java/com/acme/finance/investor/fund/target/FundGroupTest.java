package com.acme.finance.investor.fund.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundGroupTest {
    @Test
    void startsInNew() {
        FundGroup item = FundGroups.newFundGroup("code-464", "title-49");
        assertEquals(FundGroupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        FundGroup item = FundGroups.newFundGroup("code-464", "title-49");
        try {
            item.moveTo(FundGroupStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundGroupStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FundGroup item = FundGroups.newFundGroup("code-464", "title-49");
        item.setStatus(FundGroupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundGroupStatus.NEW), "move");
    }
}
