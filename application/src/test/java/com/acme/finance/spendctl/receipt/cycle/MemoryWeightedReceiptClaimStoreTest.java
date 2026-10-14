package com.acme.finance.spendctl.receipt.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedReceiptClaimStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedReceiptClaimStore store = WeightedReceiptClaimStores.newMemoryWeightedReceiptClaimStore();
        WeightedReceiptClaim item = WeightedReceiptClaims.newWeightedReceiptClaim("code-912", "name-480");
        store.save(item);
        WeightedReceiptClaim found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
