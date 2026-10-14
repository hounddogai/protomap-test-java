package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalHeadcountPlanTierTest {
    @Test
    void startsInOpen() {
        RegionalHeadcountPlanTier item = RegionalHeadcountPlanTiers.newRegionalHeadcountPlanTier("code-376", "name-345");
        assertEquals(RegionalHeadcountPlanTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        RegionalHeadcountPlanTier item = RegionalHeadcountPlanTiers.newRegionalHeadcountPlanTier("code-376", "name-345");
        try {
            item.moveTo(RegionalHeadcountPlanTierStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalHeadcountPlanTierStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalHeadcountPlanTier item = RegionalHeadcountPlanTiers.newRegionalHeadcountPlanTier("code-376", "name-345");
        item.setStatus(RegionalHeadcountPlanTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalHeadcountPlanTierStatus.OPEN), "move");
    }
}
