package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionPlanTest {
    @Test
    void startsInDraft() {
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("code-826", "label-689");
        assertEquals(SubmissionPlanStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("code-826", "label-689");
        try {
            item.moveTo(SubmissionPlanStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionPlanStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("code-826", "label-689");
        item.setStatus(SubmissionPlanStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionPlanStatus.DRAFT), "move");
    }
}
