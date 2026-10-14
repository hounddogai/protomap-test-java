package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryValidationPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        ValidationPreferenceStore store = ValidationPreferenceStores.newMemoryValidationPreferenceStore();
        ValidationPreference item = ValidationPreferences.newValidationPreference("code-977", "label-428");
        store.save(item);
        ValidationPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
