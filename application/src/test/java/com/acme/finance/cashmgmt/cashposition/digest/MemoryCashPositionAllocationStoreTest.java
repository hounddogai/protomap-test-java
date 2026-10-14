package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionAllocationStore store = CashPositionAllocationStores.newMemoryCashPositionAllocationStore();
        CashPositionAllocation item = CashPositionAllocations.newCashPositionAllocation("code-288", "label-812");
        store.save(item);
        CashPositionAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
