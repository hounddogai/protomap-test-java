package com.acme.finance.fpna.allocation.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAllocationLedgerStoreTest {
    @Test
    void findsWhatItSaved() {
        AllocationLedgerStore store = AllocationLedgerStores.newMemoryAllocationLedgerStore();
        AllocationLedger item = AllocationLedgers.newAllocationLedger("code-654", "title-91");
        store.save(item);
        AllocationLedger found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
