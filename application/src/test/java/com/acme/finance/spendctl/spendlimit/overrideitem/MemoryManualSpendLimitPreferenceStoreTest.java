package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualSpendLimitPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualSpendLimitPreferenceStore store = ManualSpendLimitPreferenceStores.newMemoryManualSpendLimitPreferenceStore();
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("code-643", "title-297");
        store.save(item);
        ManualSpendLimitPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
