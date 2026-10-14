package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWeightedReceiptRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        WeightedReceiptRuleStore store = WeightedReceiptRuleStores.newMemoryWeightedReceiptRuleStore();
        WeightedReceiptRule item = WeightedReceiptRules.newWeightedReceiptRule("code-800", "name-316");
        store.save(item);
        WeightedReceiptRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
