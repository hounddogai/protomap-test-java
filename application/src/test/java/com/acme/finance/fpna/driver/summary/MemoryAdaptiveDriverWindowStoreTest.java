package com.acme.finance.fpna.driver.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveDriverWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveDriverWindowStore store = AdaptiveDriverWindowStores.newMemoryAdaptiveDriverWindowStore();
        AdaptiveDriverWindow item = AdaptiveDriverWindows.newAdaptiveDriverWindow("code-376", "label-810");
        store.save(item);
        AdaptiveDriverWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
