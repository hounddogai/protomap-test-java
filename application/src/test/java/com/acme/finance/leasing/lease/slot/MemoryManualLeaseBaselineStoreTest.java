package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLeaseBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLeaseBaselineStore store = ManualLeaseBaselineStores.newMemoryManualLeaseBaselineStore();
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("code-38", "name-318");
        store.save(item);
        ManualLeaseBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
