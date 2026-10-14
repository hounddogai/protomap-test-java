package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPurchaseCardTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPurchaseCardTemplateStore store = ManualPurchaseCardTemplateStores.newMemoryManualPurchaseCardTemplateStore();
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("code-695", "label-105");
        store.save(item);
        ManualPurchaseCardTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
