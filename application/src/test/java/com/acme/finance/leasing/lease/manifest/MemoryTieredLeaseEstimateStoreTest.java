package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredLeaseEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredLeaseEstimateStore store = TieredLeaseEstimateStores.newMemoryTieredLeaseEstimateStore();
        TieredLeaseEstimate item = TieredLeaseEstimates.newTieredLeaseEstimate("code-386", "title-558");
        store.save(item);
        TieredLeaseEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
