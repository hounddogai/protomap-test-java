package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseRequestStore store = LeaseRequestStores.newMemoryLeaseRequestStore();
        LeaseRequest item = LeaseRequests.newLeaseRequest("code-91", "name-441");
        store.save(item);
        LeaseRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
