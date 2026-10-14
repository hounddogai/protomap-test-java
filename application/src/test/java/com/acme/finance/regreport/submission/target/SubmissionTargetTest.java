package com.acme.finance.regreport.submission.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionTargetTest {
    @Test
    void startsInDraft() {
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("code-3", "label-370");
        assertEquals(SubmissionTargetStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("code-3", "label-370");
        try {
            item.moveTo(SubmissionTargetStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionTargetStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SubmissionTarget item = SubmissionTargets.newSubmissionTarget("code-3", "label-370");
        item.setStatus(SubmissionTargetStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionTargetStatus.DRAFT), "move");
    }
}
