package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultAllocationLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultAllocationLedgerStore store = DefaultAllocationLedgerStores.newMemoryDefaultAllocationLedgerStore();
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("code-940", "label-290");
        store.save(item);
        DefaultAllocationLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
