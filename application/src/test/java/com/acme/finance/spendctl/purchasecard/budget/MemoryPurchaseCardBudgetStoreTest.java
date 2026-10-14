package com.acme.finance.spendctl.purchasecard.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardBudgetStore store = PurchaseCardBudgetStores.newMemoryPurchaseCardBudgetStore();
        PurchaseCardBudget item = PurchaseCardBudgets.newPurchaseCardBudget("code-622", "label-593");
        store.save(item);
        PurchaseCardBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
