package com.acme.finance.closeops.elimination.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationMilestoneTest {
    @Test
    void startsInPlanned() {
        EliminationMilestone item = EliminationMilestones.newEliminationMilestone("code-743", "name-601");
        assertEquals(EliminationMilestoneStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        EliminationMilestone item = EliminationMilestones.newEliminationMilestone("code-743", "name-601");
        try {
            item.moveTo(EliminationMilestoneStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(EliminationMilestoneStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        EliminationMilestone item = EliminationMilestones.newEliminationMilestone("code-743", "name-601");
        item.setStatus(EliminationMilestoneStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(EliminationMilestoneStatus.PLANNED), "move");
    }
}
