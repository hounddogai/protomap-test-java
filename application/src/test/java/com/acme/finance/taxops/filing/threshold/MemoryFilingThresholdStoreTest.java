package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingThresholdStore store = FilingThresholdStores.newMemoryFilingThresholdStore();
        FilingThreshold item = FilingThresholds.newFilingThreshold("code-620", "name-753");
        store.save(item);
        FilingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
