package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualLeaseRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualLeaseRollupStore store = ManualLeaseRollupStores.newMemoryManualLeaseRollupStore();
        ManualLeaseRollup item = ManualLeaseRollups.newManualLeaseRollup("code-141", "name-801");
        store.save(item);
        ManualLeaseRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
