package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptPlanStore store = ReceiptPlanStores.newMemoryReceiptPlanStore();
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("code-515", "name-414");
        store.save(item);
        ReceiptPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
