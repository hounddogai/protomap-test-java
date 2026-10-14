package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureTargetStore store = ExposureTargetStores.newMemoryExposureTargetStore();
        ExposureTarget item = ExposureTargets.newExposureTarget("code-927", "label-204");
        store.save(item);
        ExposureTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
