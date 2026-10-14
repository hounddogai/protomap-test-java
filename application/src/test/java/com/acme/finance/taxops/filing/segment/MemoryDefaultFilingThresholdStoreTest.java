package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultFilingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultFilingThresholdStore store = DefaultFilingThresholdStores.newMemoryDefaultFilingThresholdStore();
        DefaultFilingThreshold item = DefaultFilingThresholds.newDefaultFilingThreshold("code-556", "title-195");
        store.save(item);
        DefaultFilingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
