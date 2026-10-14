package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantMilestoneTest {
    @Test
    void startsInDraft() {
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("code-443", "label-841");
        assertEquals(CovenantMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("code-443", "label-841");
        try {
            item.moveTo(CovenantMilestoneStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CovenantMilestoneStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("code-443", "label-841");
        item.setStatus(CovenantMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CovenantMilestoneStatus.DRAFT), "move");
    }
}
