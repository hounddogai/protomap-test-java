package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveStandalonePriceWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveStandalonePriceWindowStore store = AdaptiveStandalonePriceWindowStores.newMemoryAdaptiveStandalonePriceWindowStore();
        AdaptiveStandalonePriceWindow item = AdaptiveStandalonePriceWindows.newAdaptiveStandalonePriceWindow("code-248", "title-322");
        store.save(item);
        AdaptiveStandalonePriceWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
