package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveCapitalCallWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveCapitalCallWindowStore store = AdaptiveCapitalCallWindowStores.newMemoryAdaptiveCapitalCallWindowStore();
        AdaptiveCapitalCallWindow item = AdaptiveCapitalCallWindows.newAdaptiveCapitalCallWindow("code-205", "title-2");
        store.save(item);
        AdaptiveCapitalCallWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
