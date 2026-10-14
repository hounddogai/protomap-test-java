package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedRatingBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedRatingBudgetStore store = BatchedRatingBudgetStores.newMemoryBatchedRatingBudgetStore();
        BatchedRatingBudget item = BatchedRatingBudgets.newBatchedRatingBudget("code-165", "label-630");
        store.save(item);
        BatchedRatingBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
