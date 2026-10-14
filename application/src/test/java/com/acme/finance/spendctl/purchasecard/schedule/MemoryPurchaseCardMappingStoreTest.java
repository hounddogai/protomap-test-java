package com.acme.finance.spendctl.purchasecard.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardMappingStore store = PurchaseCardMappingStores.newMemoryPurchaseCardMappingStore();
        PurchaseCardMapping item = PurchaseCardMappings.newPurchaseCardMapping("code-311", "label-303");
        store.save(item);
        PurchaseCardMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
