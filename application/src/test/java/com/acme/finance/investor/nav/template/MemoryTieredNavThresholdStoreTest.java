package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredNavThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredNavThresholdStore store = TieredNavThresholdStores.newMemoryTieredNavThresholdStore();
        TieredNavThreshold item = TieredNavThresholds.newTieredNavThreshold("code-61", "name-931");
        store.save(item);
        TieredNavThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
