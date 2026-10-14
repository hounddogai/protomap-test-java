package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingCreditLineMilestoneTest {
    @Test
    void startsInDraft() {
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("code-2", "title-332");
        assertEquals(PendingCreditLineMilestoneStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("code-2", "title-332");
        try {
            item.moveTo(PendingCreditLineMilestoneStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingCreditLineMilestoneStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("code-2", "title-332");
        item.setStatus(PendingCreditLineMilestoneStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingCreditLineMilestoneStatus.DRAFT), "move");
    }
}
