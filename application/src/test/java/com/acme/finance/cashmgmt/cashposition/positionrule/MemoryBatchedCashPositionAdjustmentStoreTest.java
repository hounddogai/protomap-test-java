package com.acme.finance.cashmgmt.cashposition.positionrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedCashPositionAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedCashPositionAdjustmentStore store = BatchedCashPositionAdjustmentStores.newMemoryBatchedCashPositionAdjustmentStore();
        BatchedCashPositionAdjustment item = BatchedCashPositionAdjustments.newBatchedCashPositionAdjustment("code-155", "label-555");
        store.save(item);
        BatchedCashPositionAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
