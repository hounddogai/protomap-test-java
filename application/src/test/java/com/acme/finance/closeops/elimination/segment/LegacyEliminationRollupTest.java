package com.acme.finance.closeops.elimination.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyEliminationRollupTest {
    @Test
    void startsInNew() {
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("code-856", "title-184");
        assertEquals(LegacyEliminationRollupStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("code-856", "title-184");
        try {
            item.moveTo(LegacyEliminationRollupStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyEliminationRollupStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        LegacyEliminationRollup item = LegacyEliminationRollups.newLegacyEliminationRollup("code-856", "title-184");
        item.setStatus(LegacyEliminationRollupStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyEliminationRollupStatus.NEW), "move");
    }
}
