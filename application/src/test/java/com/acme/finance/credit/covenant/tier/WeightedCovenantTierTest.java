package com.acme.finance.credit.covenant.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCovenantTierTest {
    @Test
    void startsInDraft() {
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("code-30", "label-357");
        assertEquals(WeightedCovenantTierStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("code-30", "label-357");
        try {
            item.moveTo(WeightedCovenantTierStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCovenantTierStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedCovenantTier item = WeightedCovenantTiers.newWeightedCovenantTier("code-30", "label-357");
        item.setStatus(WeightedCovenantTierStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCovenantTierStatus.DRAFT), "move");
    }
}
