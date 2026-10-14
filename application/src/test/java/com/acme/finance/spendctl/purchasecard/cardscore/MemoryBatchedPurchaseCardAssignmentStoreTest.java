package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPurchaseCardAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPurchaseCardAssignmentStore store = BatchedPurchaseCardAssignmentStores.newMemoryBatchedPurchaseCardAssignmentStore();
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("code-313", "title-971");
        store.save(item);
        BatchedPurchaseCardAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
