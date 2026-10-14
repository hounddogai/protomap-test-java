package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolEstimateStore store = PoolEstimateStores.newMemoryPoolEstimateStore();
        PoolEstimate item = PoolEstimates.newPoolEstimate("code-250", "label-543");
        store.save(item);
        PoolEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
