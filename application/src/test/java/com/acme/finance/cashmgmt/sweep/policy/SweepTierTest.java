package com.acme.finance.cashmgmt.sweep.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepTierTest {
    @Test
    void startsInOpen() {
        SweepTier item = SweepTiers.newSweepTier("code-658", "label-445");
        assertEquals(SweepTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        SweepTier item = SweepTiers.newSweepTier("code-658", "label-445");
        try {
            item.moveTo(SweepTierStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SweepTierStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        SweepTier item = SweepTiers.newSweepTier("code-658", "label-445");
        item.setStatus(SweepTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SweepTierStatus.OPEN), "move");
    }
}
