package com.acme.finance.spendctl.purchasecard.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardPlanStore store = PurchaseCardPlanStores.newMemoryPurchaseCardPlanStore();
        PurchaseCardPlan item = PurchaseCardPlans.newPurchaseCardPlan("code-89", "title-326");
        store.save(item);
        PurchaseCardPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
