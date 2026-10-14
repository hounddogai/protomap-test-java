package com.acme.finance.taxops.provision.provisionpreference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingProvisionPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingProvisionPreferenceStore store = RollingProvisionPreferenceStores.newMemoryRollingProvisionPreferenceStore();
        RollingProvisionPreference item = RollingProvisionPreferences.newRollingProvisionPreference("code-30", "title-92");
        store.save(item);
        RollingProvisionPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
