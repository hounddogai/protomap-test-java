package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolPreferenceStore store = PoolPreferenceStores.newMemoryPoolPreferenceStore();
        PoolPreference item = PoolPreferences.newPoolPreference("code-814", "title-370");
        store.save(item);
        PoolPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
