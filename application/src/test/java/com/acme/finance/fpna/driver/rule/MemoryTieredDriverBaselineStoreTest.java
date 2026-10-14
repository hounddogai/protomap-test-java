package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredDriverBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredDriverBaselineStore store = TieredDriverBaselineStores.newMemoryTieredDriverBaselineStore();
        TieredDriverBaseline item = TieredDriverBaselines.newTieredDriverBaseline("code-830", "label-26");
        store.save(item);
        TieredDriverBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
