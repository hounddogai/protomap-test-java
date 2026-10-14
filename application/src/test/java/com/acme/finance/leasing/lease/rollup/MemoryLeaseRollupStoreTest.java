package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseRollupStore store = LeaseRollupStores.newMemoryLeaseRollupStore();
        LeaseRollup item = LeaseRollups.newLeaseRollup("code-18", "name-428");
        store.save(item);
        LeaseRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
