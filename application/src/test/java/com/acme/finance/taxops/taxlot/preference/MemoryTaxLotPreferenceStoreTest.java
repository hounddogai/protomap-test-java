package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotPreferenceStore store = TaxLotPreferenceStores.newMemoryTaxLotPreferenceStore();
        TaxLotPreference item = TaxLotPreferences.newTaxLotPreference("code-40", "title-959");
        store.save(item);
        TaxLotPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
