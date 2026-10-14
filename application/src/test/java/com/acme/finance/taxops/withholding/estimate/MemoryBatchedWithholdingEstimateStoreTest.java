package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedWithholdingEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedWithholdingEstimateStore store = BatchedWithholdingEstimateStores.newMemoryBatchedWithholdingEstimateStore();
        BatchedWithholdingEstimate item = BatchedWithholdingEstimates.newBatchedWithholdingEstimate("code-187", "label-277");
        store.save(item);
        BatchedWithholdingEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
