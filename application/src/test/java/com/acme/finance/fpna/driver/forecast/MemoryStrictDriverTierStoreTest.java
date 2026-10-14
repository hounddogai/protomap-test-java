package com.acme.finance.fpna.driver.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictDriverTierStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictDriverTierStore store = StrictDriverTierStores.newMemoryStrictDriverTierStore();
        StrictDriverTier item = StrictDriverTiers.newStrictDriverTier("code-811", "name-960");
        store.save(item);
        StrictDriverTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
