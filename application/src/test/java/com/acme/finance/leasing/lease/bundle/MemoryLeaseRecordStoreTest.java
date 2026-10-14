package com.acme.finance.leasing.lease.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseRecordStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseRecordStore store = LeaseRecordStores.newMemoryLeaseRecordStore();
        LeaseRecord item = LeaseRecords.newLeaseRecord("code-46", "label-795");
        store.save(item);
        LeaseRecord found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
