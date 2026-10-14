package com.acme.finance.regreport.filing.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFilingPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        FilingPreferenceStore store = FilingPreferenceStores.newMemoryFilingPreferenceStore();
        FilingPreference item = FilingPreferences.newFilingPreference("code-659", "label-421");
        store.save(item);
        FilingPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
