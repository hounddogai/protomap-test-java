package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundTierTest {
    @Test
    void startsInNew() {
        FundTier item = FundTiers.newFundTier("code-539", "title-919");
        assertEquals(FundTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        FundTier item = FundTiers.newFundTier("code-539", "title-919");
        try {
            item.moveTo(FundTierStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FundTierStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        FundTier item = FundTiers.newFundTier("code-539", "title-919");
        item.setStatus(FundTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FundTierStatus.NEW), "move");
    }
}
