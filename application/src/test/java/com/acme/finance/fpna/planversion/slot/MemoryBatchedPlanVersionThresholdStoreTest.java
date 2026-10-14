package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedPlanVersionThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedPlanVersionThresholdStore store = BatchedPlanVersionThresholdStores.newMemoryBatchedPlanVersionThresholdStore();
        BatchedPlanVersionThreshold item = BatchedPlanVersionThresholds.newBatchedPlanVersionThreshold("code-92", "label-555");
        store.save(item);
        BatchedPlanVersionThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
