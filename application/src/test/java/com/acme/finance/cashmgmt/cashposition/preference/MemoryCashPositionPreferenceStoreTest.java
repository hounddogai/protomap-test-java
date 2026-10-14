package com.acme.finance.cashmgmt.cashposition.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionPreferenceStore store = CashPositionPreferenceStores.newMemoryCashPositionPreferenceStore();
        CashPositionPreference item = CashPositionPreferences.newCashPositionPreference("code-869", "label-816");
        store.save(item);
        CashPositionPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
