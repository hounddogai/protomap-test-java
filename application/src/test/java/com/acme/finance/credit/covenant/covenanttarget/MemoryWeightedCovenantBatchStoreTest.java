package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedCovenantBatchStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedCovenantBatchStore store = WeightedCovenantBatchStores.newMemoryWeightedCovenantBatchStore();
        WeightedCovenantBatch item = WeightedCovenantBatches.newWeightedCovenantBatch("code-614", "name-458");
        store.save(item);
        WeightedCovenantBatch found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
