package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyFilingThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyFilingThresholdStore store = LegacyFilingThresholdStores.newMemoryLegacyFilingThresholdStore();
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("code-667", "name-185");
        store.save(item);
        LegacyFilingThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
