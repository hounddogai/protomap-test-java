package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnMilestoneTest {
    @Test
    void startsInPlanned() {
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("code-242", "name-587");
        assertEquals(StatutoryReturnMilestoneStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("code-242", "name-587");
        try {
            item.moveTo(StatutoryReturnMilestoneStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnMilestoneStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StatutoryReturnMilestone item = StatutoryReturnMilestones.newStatutoryReturnMilestone("code-242", "name-587");
        item.setStatus(StatutoryReturnMilestoneStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnMilestoneStatus.PLANNED), "move");
    }
}
