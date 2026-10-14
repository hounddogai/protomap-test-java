package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureThresholdStore store = ExposureThresholdStores.newMemoryExposureThresholdStore();
        ExposureThreshold item = ExposureThresholds.newExposureThreshold("code-964", "label-257");
        store.save(item);
        ExposureThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
