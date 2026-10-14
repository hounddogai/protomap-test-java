package com.acme.finance.credit.limitbreach.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientLimitBreachPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientLimitBreachPreferenceStore store = LenientLimitBreachPreferenceStores.newMemoryLenientLimitBreachPreferenceStore();
        LenientLimitBreachPreference item = LenientLimitBreachPreferences.newLenientLimitBreachPreference("code-946", "label-606");
        store.save(item);
        LenientLimitBreachPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
