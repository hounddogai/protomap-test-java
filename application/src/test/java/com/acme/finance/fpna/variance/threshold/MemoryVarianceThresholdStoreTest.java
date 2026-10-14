package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceThresholdStore store = VarianceThresholdStores.newMemoryVarianceThresholdStore();
        VarianceThreshold item = VarianceThresholds.newVarianceThreshold("code-627", "name-58");
        store.save(item);
        VarianceThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
