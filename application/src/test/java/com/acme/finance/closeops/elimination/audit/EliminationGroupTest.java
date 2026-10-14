package com.acme.finance.closeops.elimination.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationGroupTest {
    @Test
    void startsInIdle() {
        EliminationGroup item = EliminationGroups.newEliminationGroup("code-92", "label-341");
        assertEquals(EliminationGroupStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        EliminationGroup item = EliminationGroups.newEliminationGroup("code-92", "label-341");
        try {
            item.moveTo(EliminationGroupStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationGroupStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        EliminationGroup item = EliminationGroups.newEliminationGroup("code-92", "label-341");
        item.setStatus(EliminationGroupStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationGroupStatus.IDLE), "move");
    }
}
