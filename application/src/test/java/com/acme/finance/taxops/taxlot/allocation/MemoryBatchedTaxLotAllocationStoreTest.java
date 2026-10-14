package com.acme.finance.taxops.taxlot.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedTaxLotAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedTaxLotAllocationStore store = BatchedTaxLotAllocationStores.newMemoryBatchedTaxLotAllocationStore();
        BatchedTaxLotAllocation item = BatchedTaxLotAllocations.newBatchedTaxLotAllocation("code-7", "name-696");
        store.save(item);
        BatchedTaxLotAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
