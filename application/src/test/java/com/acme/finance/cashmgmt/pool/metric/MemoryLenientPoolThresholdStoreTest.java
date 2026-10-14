package com.acme.finance.cashmgmt.pool.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientPoolThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientPoolThresholdStore store = LenientPoolThresholdStores.newMemoryLenientPoolThresholdStore();
        LenientPoolThreshold item = LenientPoolThresholds.newLenientPoolThreshold("code-21", "label-579");
        store.save(item);
        LenientPoolThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
