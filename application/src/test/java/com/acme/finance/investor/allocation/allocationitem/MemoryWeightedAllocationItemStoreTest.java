package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedAllocationItemStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedAllocationItemStore store = WeightedAllocationItemStores.newMemoryWeightedAllocationItemStore();
        WeightedAllocationItem item = WeightedAllocationItems.newWeightedAllocationItem("code-941", "label-837");
        store.save(item);
        WeightedAllocationItem found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
