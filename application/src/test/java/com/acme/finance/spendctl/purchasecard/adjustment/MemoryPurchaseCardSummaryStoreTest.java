package com.acme.finance.spendctl.purchasecard.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardSummaryStore store = PurchaseCardSummaryStores.newMemoryPurchaseCardSummaryStore();
        PurchaseCardSummary item = PurchaseCardSummaries.newPurchaseCardSummary("code-754", "name-238");
        store.save(item);
        PurchaseCardSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
