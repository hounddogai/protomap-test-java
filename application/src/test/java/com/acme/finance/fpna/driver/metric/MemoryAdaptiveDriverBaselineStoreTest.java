package com.acme.finance.fpna.driver.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveDriverBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveDriverBaselineStore store = AdaptiveDriverBaselineStores.newMemoryAdaptiveDriverBaselineStore();
        AdaptiveDriverBaseline item = AdaptiveDriverBaselines.newAdaptiveDriverBaseline("code-491", "label-265");
        store.save(item);
        AdaptiveDriverBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
