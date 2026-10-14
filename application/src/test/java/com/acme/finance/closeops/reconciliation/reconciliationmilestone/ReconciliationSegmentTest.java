package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationSegmentTest {
    @Test
    void startsInOpen() {
        ReconciliationSegment item = ReconciliationSegments.newReconciliationSegment("code-616", "title-222");
        assertEquals(ReconciliationSegmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ReconciliationSegment item = ReconciliationSegments.newReconciliationSegment("code-616", "title-222");
        try {
            item.moveTo(ReconciliationSegmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationSegmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ReconciliationSegment item = ReconciliationSegments.newReconciliationSegment("code-616", "title-222");
        item.setStatus(ReconciliationSegmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationSegmentStatus.OPEN), "move");
    }
}
