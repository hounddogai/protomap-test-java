package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedAllocationAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedAllocationAdjustmentStore store = CappedAllocationAdjustmentStores.newMemoryCappedAllocationAdjustmentStore();
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("code-733", "label-322");
        store.save(item);
        CappedAllocationAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
