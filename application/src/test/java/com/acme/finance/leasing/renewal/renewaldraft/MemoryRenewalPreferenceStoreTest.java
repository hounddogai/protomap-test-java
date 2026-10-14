package com.acme.finance.leasing.renewal.renewaldraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalPreferenceStore store = RenewalPreferenceStores.newMemoryRenewalPreferenceStore();
        RenewalPreference item = RenewalPreferences.newRenewalPreference("code-593", "name-603");
        store.save(item);
        RenewalPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
