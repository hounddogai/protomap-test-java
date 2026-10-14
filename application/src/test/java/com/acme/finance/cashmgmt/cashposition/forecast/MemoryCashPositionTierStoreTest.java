package com.acme.finance.cashmgmt.cashposition.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionTierStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionTierStore store = CashPositionTierStores.newMemoryCashPositionTierStore();
        CashPositionTier item = CashPositionTiers.newCashPositionTier("code-153", "name-376");
        store.save(item);
        CashPositionTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
