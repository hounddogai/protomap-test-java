package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseEntryStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseEntryStore store = LeaseEntryStores.newMemoryLeaseEntryStore();
        LeaseEntry item = LeaseEntries.newLeaseEntry("code-231", "title-891");
        store.save(item);
        LeaseEntry found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
