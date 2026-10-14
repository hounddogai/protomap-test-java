package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackFundPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackFundPreferenceStore store = FallbackFundPreferenceStores.newMemoryFallbackFundPreferenceStore();
        FallbackFundPreference item = FallbackFundPreferences.newFallbackFundPreference("code-880", "label-570");
        store.save(item);
        FallbackFundPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
