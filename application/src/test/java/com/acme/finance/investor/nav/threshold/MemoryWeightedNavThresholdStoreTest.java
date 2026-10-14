package com.acme.finance.investor.nav.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedNavThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedNavThresholdStore store = WeightedNavThresholdStores.newMemoryWeightedNavThresholdStore();
        WeightedNavThreshold item = WeightedNavThresholds.newWeightedNavThreshold("code-732", "label-898");
        store.save(item);
        WeightedNavThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
