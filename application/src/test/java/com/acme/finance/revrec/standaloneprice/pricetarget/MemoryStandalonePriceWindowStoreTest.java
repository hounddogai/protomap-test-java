package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceWindowStore store = StandalonePriceWindowStores.newMemoryStandalonePriceWindowStore();
        StandalonePriceWindow item = StandalonePriceWindows.newStandalonePriceWindow("code-227", "label-201");
        store.save(item);
        StandalonePriceWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
