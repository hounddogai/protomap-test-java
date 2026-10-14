package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLeaseThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        LeaseThresholdStore store = LeaseThresholdStores.newMemoryLeaseThresholdStore();
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("code-973", "title-60");
        store.save(item);
        LeaseThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
