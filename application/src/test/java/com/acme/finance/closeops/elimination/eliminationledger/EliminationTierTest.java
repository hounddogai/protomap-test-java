package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationTierTest {
    @Test
    void startsInPlanned() {
        EliminationTier item = EliminationTiers.newEliminationTier("code-507", "name-713");
        assertEquals(EliminationTierStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        EliminationTier item = EliminationTiers.newEliminationTier("code-507", "name-713");
        try {
            item.moveTo(EliminationTierStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationTierStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        EliminationTier item = EliminationTiers.newEliminationTier("code-507", "name-713");
        item.setStatus(EliminationTierStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationTierStatus.PLANNED), "move");
    }
}
