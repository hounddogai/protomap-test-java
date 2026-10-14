package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedLimitBreachAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedLimitBreachAdjustmentStore store = BatchedLimitBreachAdjustmentStores.newMemoryBatchedLimitBreachAdjustmentStore();
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("code-950", "title-118");
        store.save(item);
        BatchedLimitBreachAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
