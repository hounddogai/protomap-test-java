package com.acme.finance.closeops.elimination.eliminationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyEliminationTierTest {
    @Test
    void startsInRequested() {
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("code-142", "name-125");
        assertEquals(LegacyEliminationTierStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("code-142", "name-125");
        try {
            item.moveTo(LegacyEliminationTierStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyEliminationTierStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyEliminationTier item = LegacyEliminationTiers.newLegacyEliminationTier("code-142", "name-125");
        item.setStatus(LegacyEliminationTierStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyEliminationTierStatus.REQUESTED), "move");
    }
}
