package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseBaselineStore store = LeaseBaselineStores.newMemoryLeaseBaselineStore();
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("code-178", "name-997");
        store.save(item);
        LeaseBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
