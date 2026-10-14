package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeasePreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        LeasePreferenceStore store = LeasePreferenceStores.newMemoryLeasePreferenceStore();
        LeasePreference item = LeasePreferences.newLeasePreference("code-14", "label-967");
        store.save(item);
        LeasePreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
