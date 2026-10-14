package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallMilestoneTest {
    @Test
    void startsInDraft() {
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("code-93", "label-143");
        assertEquals(CapitalCallMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("code-93", "label-143");
        try {
            item.moveTo(CapitalCallMilestoneStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallMilestoneStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("code-93", "label-143");
        item.setStatus(CapitalCallMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallMilestoneStatus.DRAFT), "move");
    }
}
