package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptTierStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptTierStore store = ReceiptTierStores.newMemoryReceiptTierStore();
        ReceiptTier item = ReceiptTiers.newReceiptTier("code-419", "label-881");
        store.save(item);
        ReceiptTier found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
