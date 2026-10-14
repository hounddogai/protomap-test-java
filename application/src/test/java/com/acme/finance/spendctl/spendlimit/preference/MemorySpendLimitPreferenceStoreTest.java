package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitPreferenceStore store = SpendLimitPreferenceStores.newMemorySpendLimitPreferenceStore();
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("code-608", "title-3");
        store.save(item);
        SpendLimitPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
