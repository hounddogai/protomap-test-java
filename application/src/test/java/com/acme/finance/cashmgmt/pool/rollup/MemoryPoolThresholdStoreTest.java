package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolThresholdStore store = PoolThresholdStores.newMemoryPoolThresholdStore();
        PoolThreshold item = PoolThresholds.newPoolThreshold("code-848", "title-371");
        store.save(item);
        PoolThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
