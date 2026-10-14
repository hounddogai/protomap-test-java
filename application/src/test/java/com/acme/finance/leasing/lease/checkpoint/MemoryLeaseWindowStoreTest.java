package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseWindowStore store = LeaseWindowStores.newMemoryLeaseWindowStore();
        LeaseWindow item = LeaseWindows.newLeaseWindow("code-280", "name-97");
        store.save(item);
        LeaseWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
