package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineMilestoneTest {
    @Test
    void startsInNew() {
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("code-7", "name-505");
        assertEquals(CreditLineMilestoneStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("code-7", "name-505");
        try {
            item.moveTo(CreditLineMilestoneStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineMilestoneStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        CreditLineMilestone item = CreditLineMilestones.newCreditLineMilestone("code-7", "name-505");
        item.setStatus(CreditLineMilestoneStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineMilestoneStatus.NEW), "move");
    }
}
