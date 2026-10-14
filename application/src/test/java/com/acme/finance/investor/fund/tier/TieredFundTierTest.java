package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredFundTierTest {
    @Test
    void startsInOpen() {
        TieredFundTier item = TieredFundTiers.newTieredFundTier("code-385", "label-303");
        assertEquals(TieredFundTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        TieredFundTier item = TieredFundTiers.newTieredFundTier("code-385", "label-303");
        try {
            item.moveTo(TieredFundTierStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredFundTierStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredFundTier item = TieredFundTiers.newTieredFundTier("code-385", "label-303");
        item.setStatus(TieredFundTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredFundTierStatus.OPEN), "move");
    }
}
