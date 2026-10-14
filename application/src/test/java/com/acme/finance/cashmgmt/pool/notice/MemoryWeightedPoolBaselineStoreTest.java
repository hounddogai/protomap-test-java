package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedPoolBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedPoolBaselineStore store = WeightedPoolBaselineStores.newMemoryWeightedPoolBaselineStore();
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("code-89", "title-525");
        store.save(item);
        WeightedPoolBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
