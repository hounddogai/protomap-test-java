package com.acme.finance.leasing.lease.leaserollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredLeaseRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredLeaseRollupStore store = TieredLeaseRollupStores.newMemoryTieredLeaseRollupStore();
        TieredLeaseRollup item = TieredLeaseRollups.newTieredLeaseRollup("code-854", "name-200");
        store.save(item);
        TieredLeaseRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
