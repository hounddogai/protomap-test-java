package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepVarianceStore store = SweepVarianceStores.newMemorySweepVarianceStore();
        SweepVariance item = SweepVariances.newSweepVariance("code-179", "name-13");
        store.save(item);
        SweepVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
