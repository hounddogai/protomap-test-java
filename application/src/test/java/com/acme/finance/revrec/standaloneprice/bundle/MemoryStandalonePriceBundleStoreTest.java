package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceBundleStore store = StandalonePriceBundleStores.newMemoryStandalonePriceBundleStore();
        StandalonePriceBundle item = StandalonePriceBundles.newStandalonePriceBundle("code-594", "title-989");
        store.save(item);
        StandalonePriceBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
