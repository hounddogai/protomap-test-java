package com.acme.finance.taxops.taxreturn.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxReturnAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxReturnAllocationStore store = TaxReturnAllocationStores.newMemoryTaxReturnAllocationStore();
        TaxReturnAllocation item = TaxReturnAllocations.newTaxReturnAllocation("code-921", "label-312");
        store.save(item);
        TaxReturnAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
