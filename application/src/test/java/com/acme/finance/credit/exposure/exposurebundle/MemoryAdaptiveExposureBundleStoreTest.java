package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveExposureBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveExposureBundleStore store = AdaptiveExposureBundleStores.newMemoryAdaptiveExposureBundleStore();
        AdaptiveExposureBundle item = AdaptiveExposureBundles.newAdaptiveExposureBundle("code-593", "title-727");
        store.save(item);
        AdaptiveExposureBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
