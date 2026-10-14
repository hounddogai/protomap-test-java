package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedExposureBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedExposureBundleStore store = BatchedExposureBundleStores.newMemoryBatchedExposureBundleStore();
        BatchedExposureBundle item = BatchedExposureBundles.newBatchedExposureBundle("code-770", "name-692");
        store.save(item);
        BatchedExposureBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
