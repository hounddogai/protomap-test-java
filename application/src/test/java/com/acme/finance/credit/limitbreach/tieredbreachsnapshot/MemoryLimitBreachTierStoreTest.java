package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachTierStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachTierStore store = LimitBreachTierStores.newMemoryLimitBreachTierStore();
        LimitBreachTier item = LimitBreachTiers.newLimitBreachTier("code-307", "name-732");
        store.save(item);
        LimitBreachTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
