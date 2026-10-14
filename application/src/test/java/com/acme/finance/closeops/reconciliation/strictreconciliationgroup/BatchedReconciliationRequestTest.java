package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationRequestTest {
    @Test
    void startsInPlanned() {
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("code-898", "name-425");
        assertEquals(BatchedReconciliationRequestStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("code-898", "name-425");
        try {
            item.moveTo(BatchedReconciliationRequestStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedReconciliationRequestStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("code-898", "name-425");
        item.setStatus(BatchedReconciliationRequestStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedReconciliationRequestStatus.PLANNED), "move");
    }
}
