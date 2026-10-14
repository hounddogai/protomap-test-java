package com.acme.finance.regreport.submission.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultSubmissionSegmentTest {
    @Test
    void startsInCreated() {
        DefaultSubmissionSegment item = DefaultSubmissionSegments.newDefaultSubmissionSegment("code-323", "title-540");
        assertEquals(DefaultSubmissionSegmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DefaultSubmissionSegment item = DefaultSubmissionSegments.newDefaultSubmissionSegment("code-323", "title-540");
        try {
            item.moveTo(DefaultSubmissionSegmentStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultSubmissionSegmentStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultSubmissionSegment item = DefaultSubmissionSegments.newDefaultSubmissionSegment("code-323", "title-540");
        item.setStatus(DefaultSubmissionSegmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultSubmissionSegmentStatus.CREATED), "move");
    }
}
