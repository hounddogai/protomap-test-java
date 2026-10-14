package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedSpendLimitSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedSpendLimitSlotStore store = BatchedSpendLimitSlotStores.newMemoryBatchedSpendLimitSlotStore();
        BatchedSpendLimitSlot item = BatchedSpendLimitSlots.newBatchedSpendLimitSlot("code-508", "name-654");
        store.save(item);
        BatchedSpendLimitSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
