package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalReceiptRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalReceiptRuleStore store = RegionalReceiptRuleStores.newMemoryRegionalReceiptRuleStore();
        RegionalReceiptRule item = RegionalReceiptRules.newRegionalReceiptRule("code-263", "title-535");
        store.save(item);
        RegionalReceiptRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
