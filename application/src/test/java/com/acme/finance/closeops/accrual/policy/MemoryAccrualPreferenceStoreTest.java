package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAccrualPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        AccrualPreferenceStore store = AccrualPreferenceStores.newMemoryAccrualPreferenceStore();
        AccrualPreference item = AccrualPreferences.newAccrualPreference("code-602", "title-579");
        store.save(item);
        AccrualPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
