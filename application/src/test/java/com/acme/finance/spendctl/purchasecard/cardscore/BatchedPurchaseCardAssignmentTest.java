package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAssignmentTest {
    @Test
    void startsInCreated() {
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("code-313", "title-971");
        assertEquals(BatchedPurchaseCardAssignmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("code-313", "title-971");
        try {
            item.moveTo(BatchedPurchaseCardAssignmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedPurchaseCardAssignmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("code-313", "title-971");
        item.setStatus(BatchedPurchaseCardAssignmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedPurchaseCardAssignmentStatus.CREATED), "move");
    }
}
