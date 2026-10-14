package com.acme.finance.fpna.variance.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryVarianceThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryVarianceThresholdStore store = PrimaryVarianceThresholdStores.newMemoryPrimaryVarianceThresholdStore();
        PrimaryVarianceThreshold item = PrimaryVarianceThresholds.newPrimaryVarianceThreshold("code-939", "name-980");
        store.save(item);
        PrimaryVarianceThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
