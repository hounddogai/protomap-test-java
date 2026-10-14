package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePricePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePricePreferenceStore store = StandalonePricePreferenceStores.newMemoryStandalonePricePreferenceStore();
        StandalonePricePreference item = StandalonePricePreferences.newStandalonePricePreference("code-570", "name-981");
        store.save(item);
        StandalonePricePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
