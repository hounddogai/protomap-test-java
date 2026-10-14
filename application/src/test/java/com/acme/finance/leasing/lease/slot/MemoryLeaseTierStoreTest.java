package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseTierStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseTierStore store = LeaseTierStores.newMemoryLeaseTierStore();
        LeaseTier item = LeaseTiers.newLeaseTier("code-285", "label-467");
        store.save(item);
        LeaseTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
