package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachPreferenceStore store = LimitBreachPreferenceStores.newMemoryLimitBreachPreferenceStore();
        LimitBreachPreference item = LimitBreachPreferences.newLimitBreachPreference("code-928", "name-342");
        store.save(item);
        LimitBreachPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
