package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionEntryStore store = CashPositionEntryStores.newMemoryCashPositionEntryStore();
        CashPositionEntry item = CashPositionEntries.newCashPositionEntry("code-155", "label-876");
        store.save(item);
        CashPositionEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
