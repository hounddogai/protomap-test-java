package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationPreferenceStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationPreferenceStore store = AllocationPreferenceStores.newMemoryAllocationPreferenceStore();
        AllocationPreference item = AllocationPreferences.newAllocationPreference("code-397", "title-368");
        store.save(item);
        AllocationPreference found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
