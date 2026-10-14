package com.acme.finance.closeops.accrual.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAccrualPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAccrualPreferenceStore store = LegacyAccrualPreferenceStores.newMemoryLegacyAccrualPreferenceStore();
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("code-913", "label-965");
        store.save(item);
        LegacyAccrualPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
