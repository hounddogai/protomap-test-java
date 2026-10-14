package com.acme.finance.fpna.variance.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceBundleStore store = VarianceBundleStores.newMemoryVarianceBundleStore();
        VarianceBundle item = VarianceBundles.newVarianceBundle("code-192", "name-23");
        store.save(item);
        VarianceBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
