package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFundPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        FundPreferenceStore store = FundPreferenceStores.newMemoryFundPreferenceStore();
        FundPreference item = FundPreferences.newFundPreference("code-163", "name-792");
        store.save(item);
        FundPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
