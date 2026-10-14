package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedWithholdingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedWithholdingThresholdStore store = BatchedWithholdingThresholdStores.newMemoryBatchedWithholdingThresholdStore();
        BatchedWithholdingThreshold item = BatchedWithholdingThresholds.newBatchedWithholdingThreshold("code-907", "title-825");
        store.save(item);
        BatchedWithholdingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
