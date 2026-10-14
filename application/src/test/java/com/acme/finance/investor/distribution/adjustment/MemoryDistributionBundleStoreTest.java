package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionBundleStore store = DistributionBundleStores.newMemoryDistributionBundleStore();
        DistributionBundle item = DistributionBundles.newDistributionBundle("code-881", "name-476");
        store.save(item);
        DistributionBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
