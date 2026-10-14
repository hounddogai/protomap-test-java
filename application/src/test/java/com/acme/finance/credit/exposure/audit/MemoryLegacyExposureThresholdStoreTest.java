package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyExposureThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyExposureThresholdStore store = LegacyExposureThresholdStores.newMemoryLegacyExposureThresholdStore();
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("code-225", "name-390");
        store.save(item);
        LegacyExposureThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
