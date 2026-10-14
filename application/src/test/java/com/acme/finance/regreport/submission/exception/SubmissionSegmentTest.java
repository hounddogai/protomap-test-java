package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionSegmentTest {
    @Test
    void startsInRequested() {
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("code-685", "name-391");
        assertEquals(SubmissionSegmentStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("code-685", "name-391");
        try {
            item.moveTo(SubmissionSegmentStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(SubmissionSegmentStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        SubmissionSegment item = SubmissionSegments.newSubmissionSegment("code-685", "name-391");
        item.setStatus(SubmissionSegmentStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(SubmissionSegmentStatus.REQUESTED), "move");
    }
}
