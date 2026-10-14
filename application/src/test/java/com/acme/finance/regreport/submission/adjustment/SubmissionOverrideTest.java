package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionOverrideTest {
    @Test
    void startsInDraft() {
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("code-509", "label-652");
        assertEquals(SubmissionOverrideStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("code-509", "label-652");
        try {
            item.moveTo(SubmissionOverrideStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionOverrideStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        SubmissionOverride item = SubmissionOverrides.newSubmissionOverride("code-509", "label-652");
        item.setStatus(SubmissionOverrideStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionOverrideStatus.DRAFT), "move");
    }
}
