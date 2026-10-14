package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultProvisionPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultProvisionPreferenceStore store = DefaultProvisionPreferenceStores.newMemoryDefaultProvisionPreferenceStore();
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("code-977", "name-508");
        store.save(item);
        DefaultProvisionPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
