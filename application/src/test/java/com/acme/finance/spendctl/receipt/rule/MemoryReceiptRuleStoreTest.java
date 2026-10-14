package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptRuleStore store = ReceiptRuleStores.newMemoryReceiptRuleStore();
        ReceiptRule item = ReceiptRules.newReceiptRule("code-688", "title-48");
        store.save(item);
        ReceiptRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
