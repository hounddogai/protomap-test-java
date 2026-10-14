package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureBundleStore store = ExposureBundleStores.newMemoryExposureBundleStore();
        ExposureBundle item = ExposureBundles.newExposureBundle("code-969", "title-648");
        store.save(item);
        ExposureBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
