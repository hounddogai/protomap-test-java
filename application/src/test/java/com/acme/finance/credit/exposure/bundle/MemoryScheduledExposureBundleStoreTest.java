package com.acme.finance.credit.exposure.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledExposureBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledExposureBundleStore store = ScheduledExposureBundleStores.newMemoryScheduledExposureBundleStore();
        ScheduledExposureBundle item = ScheduledExposureBundles.newScheduledExposureBundle("code-909", "name-500");
        store.save(item);
        ScheduledExposureBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
