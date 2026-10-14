package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryReceiptRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryReceiptRuleStore store = PrimaryReceiptRuleStores.newMemoryPrimaryReceiptRuleStore();
        PrimaryReceiptRule item = PrimaryReceiptRules.newPrimaryReceiptRule("code-377", "name-979");
        store.save(item);
        PrimaryReceiptRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
