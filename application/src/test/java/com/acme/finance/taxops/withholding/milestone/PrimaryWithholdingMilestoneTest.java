package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryWithholdingMilestoneTest {
    @Test
    void startsInPlanned() {
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("code-588", "label-116");
        assertEquals(PrimaryWithholdingMilestoneStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("code-588", "label-116");
        try {
            item.moveTo(PrimaryWithholdingMilestoneStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PrimaryWithholdingMilestoneStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        PrimaryWithholdingMilestone item = PrimaryWithholdingMilestones.newPrimaryWithholdingMilestone("code-588", "label-116");
        item.setStatus(PrimaryWithholdingMilestoneStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PrimaryWithholdingMilestoneStatus.PLANNED), "move");
    }
}
