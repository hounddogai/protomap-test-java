package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationReviewTest {
    @Test
    void startsInNew() {
        ReconciliationReview item = ReconciliationReviews.newReconciliationReview("code-346", "title-872");
        assertEquals(ReconciliationReviewStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        ReconciliationReview item = ReconciliationReviews.newReconciliationReview("code-346", "title-872");
        try {
            item.moveTo(ReconciliationReviewStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ReconciliationReviewStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ReconciliationReview item = ReconciliationReviews.newReconciliationReview("code-346", "title-872");
        item.setStatus(ReconciliationReviewStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ReconciliationReviewStatus.NEW), "move");
    }
}
