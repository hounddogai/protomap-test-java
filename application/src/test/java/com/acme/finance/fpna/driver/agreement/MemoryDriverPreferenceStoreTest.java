package com.acme.finance.fpna.driver.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverPreferenceStore store = DriverPreferenceStores.newMemoryDriverPreferenceStore();
        DriverPreference item = DriverPreferences.newDriverPreference("code-244", "label-348");
        store.save(item);
        DriverPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
