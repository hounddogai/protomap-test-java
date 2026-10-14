package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackReceiptBudgetStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackReceiptBudgetStore store = FallbackReceiptBudgetStores.newMemoryFallbackReceiptBudgetStore();
        FallbackReceiptBudget item = FallbackReceiptBudgets.newFallbackReceiptBudget("code-693", "label-229");
        store.save(item);
        FallbackReceiptBudget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
