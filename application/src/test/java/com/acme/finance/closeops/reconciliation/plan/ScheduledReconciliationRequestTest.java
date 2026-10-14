package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestTest {
    @Test
    void startsInOpen() {
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("code-961", "title-148");
        assertEquals(ScheduledReconciliationRequestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("code-961", "title-148");
        try {
            item.moveTo(ScheduledReconciliationRequestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledReconciliationRequestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("code-961", "title-148");
        item.setStatus(ScheduledReconciliationRequestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledReconciliationRequestStatus.OPEN), "move");
    }
}
