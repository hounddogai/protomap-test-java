package com.acme.finance.credit.covenant.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantPreferenceStore store = CovenantPreferenceStores.newMemoryCovenantPreferenceStore();
        CovenantPreference item = CovenantPreferences.newCovenantPreference("code-791", "label-816");
        store.save(item);
        CovenantPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
