package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultLeaseTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultLeaseTargetStore store = DefaultLeaseTargetStores.newMemoryDefaultLeaseTargetStore();
        DefaultLeaseTarget item = DefaultLeaseTargets.newDefaultLeaseTarget("code-173", "label-460");
        store.save(item);
        DefaultLeaseTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
