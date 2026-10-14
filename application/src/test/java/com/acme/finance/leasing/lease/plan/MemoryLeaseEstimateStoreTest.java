package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseEstimateStore store = LeaseEstimateStores.newMemoryLeaseEstimateStore();
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("code-587", "label-650");
        store.save(item);
        LeaseEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
