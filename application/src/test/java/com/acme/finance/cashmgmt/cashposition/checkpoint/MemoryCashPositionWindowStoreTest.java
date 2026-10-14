package com.acme.finance.cashmgmt.cashposition.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionWindowStore store = CashPositionWindowStores.newMemoryCashPositionWindowStore();
        CashPositionWindow item = CashPositionWindows.newCashPositionWindow("code-65", "name-883");
        store.save(item);
        CashPositionWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
