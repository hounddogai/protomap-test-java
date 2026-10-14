package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedPlanVersionTierTest {
    @Test
    void startsInOpen() {
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("code-764", "title-419");
        assertEquals(WeightedPlanVersionTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("code-764", "title-419");
        try {
            item.moveTo(WeightedPlanVersionTierStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedPlanVersionTierStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedPlanVersionTier item = WeightedPlanVersionTiers.newWeightedPlanVersionTier("code-764", "title-419");
        item.setStatus(WeightedPlanVersionTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedPlanVersionTierStatus.OPEN), "move");
    }
}
