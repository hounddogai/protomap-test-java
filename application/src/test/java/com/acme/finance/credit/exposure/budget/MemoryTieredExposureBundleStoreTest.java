package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredExposureBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredExposureBundleStore store = TieredExposureBundleStores.newMemoryTieredExposureBundleStore();
        TieredExposureBundle item = TieredExposureBundles.newTieredExposureBundle("code-544", "name-22");
        store.save(item);
        TieredExposureBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
