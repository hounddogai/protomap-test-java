package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSubmissionAdjustmentTest {
    @Test
    void startsInCreated() {
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("code-628", "label-519");
        assertEquals(StrictSubmissionAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("code-628", "label-519");
        try {
            item.moveTo(StrictSubmissionAdjustmentStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictSubmissionAdjustmentStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StrictSubmissionAdjustment item = StrictSubmissionAdjustments.newStrictSubmissionAdjustment("code-628", "label-519");
        item.setStatus(StrictSubmissionAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictSubmissionAdjustmentStatus.CREATED), "move");
    }
}
