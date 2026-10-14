package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFundTierTest {
    @Test
    void startsInNew() {
        RollingFundTier item = RollingFundTiers.newRollingFundTier("code-993", "title-113");
        assertEquals(RollingFundTierStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        RollingFundTier item = RollingFundTiers.newRollingFundTier("code-993", "title-113");
        try {
            item.moveTo(RollingFundTierStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFundTierStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RollingFundTier item = RollingFundTiers.newRollingFundTier("code-993", "title-113");
        item.setStatus(RollingFundTierStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFundTierStatus.NEW), "move");
    }
}
