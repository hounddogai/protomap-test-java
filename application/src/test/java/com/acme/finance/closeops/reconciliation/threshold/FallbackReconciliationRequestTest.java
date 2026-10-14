package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackReconciliationRequestTest {
    @Test
    void startsInOpen() {
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("code-408", "title-358");
        assertEquals(FallbackReconciliationRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("code-408", "title-358");
        try {
            item.moveTo(FallbackReconciliationRequestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackReconciliationRequestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        FallbackReconciliationRequest item = FallbackReconciliationRequests.newFallbackReconciliationRequest("code-408", "title-358");
        item.setStatus(FallbackReconciliationRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackReconciliationRequestStatus.OPEN), "move");
    }
}
