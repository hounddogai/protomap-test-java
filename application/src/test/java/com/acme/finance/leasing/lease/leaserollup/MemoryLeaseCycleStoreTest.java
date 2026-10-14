package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseCycleStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseCycleStore store = LeaseCycleStores.newMemoryLeaseCycleStore();
        LeaseCycle item = LeaseCycles.newLeaseCycle("code-495", "name-606");
        store.save(item);
        LeaseCycle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
