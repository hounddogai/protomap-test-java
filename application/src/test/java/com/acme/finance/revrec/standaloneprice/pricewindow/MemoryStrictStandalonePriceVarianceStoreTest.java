package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictStandalonePriceVarianceStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictStandalonePriceVarianceStore store = StrictStandalonePriceVarianceStores.newMemoryStrictStandalonePriceVarianceStore();
        StrictStandalonePriceVariance item = StrictStandalonePriceVariances.newStrictStandalonePriceVariance("code-981", "name-309");
        store.save(item);
        StrictStandalonePriceVariance found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
