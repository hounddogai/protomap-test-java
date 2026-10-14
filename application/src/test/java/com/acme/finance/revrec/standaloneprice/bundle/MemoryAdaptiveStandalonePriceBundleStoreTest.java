package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveStandalonePriceBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveStandalonePriceBundleStore store = AdaptiveStandalonePriceBundleStores.newMemoryAdaptiveStandalonePriceBundleStore();
        AdaptiveStandalonePriceBundle item = AdaptiveStandalonePriceBundles.newAdaptiveStandalonePriceBundle("code-625", "label-676");
        store.save(item);
        AdaptiveStandalonePriceBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
