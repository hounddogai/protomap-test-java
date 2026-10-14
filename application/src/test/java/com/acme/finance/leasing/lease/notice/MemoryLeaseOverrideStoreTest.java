package com.acme.finance.leasing.lease.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseOverrideStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseOverrideStore store = LeaseOverrideStores.newMemoryLeaseOverrideStore();
        LeaseOverride item = LeaseOverrides.newLeaseOverride("code-226", "label-461");
        store.save(item);
        LeaseOverride found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
