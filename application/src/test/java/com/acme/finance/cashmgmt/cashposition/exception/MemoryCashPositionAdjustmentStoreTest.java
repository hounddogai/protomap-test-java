package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionAdjustmentStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionAdjustmentStore store = CashPositionAdjustmentStores.newMemoryCashPositionAdjustmentStore();
        CashPositionAdjustment item = CashPositionAdjustments.newCashPositionAdjustment("code-248", "label-43");
        store.save(item);
        CashPositionAdjustment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
