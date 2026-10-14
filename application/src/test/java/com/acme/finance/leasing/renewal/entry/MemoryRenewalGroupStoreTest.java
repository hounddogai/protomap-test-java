package com.acme.finance.leasing.renewal.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRenewalGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        RenewalGroupStore store = RenewalGroupStores.newMemoryRenewalGroupStore();
        RenewalGroup item = RenewalGroups.newRenewalGroup("code-230", "title-10");
        store.save(item);
        RenewalGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
