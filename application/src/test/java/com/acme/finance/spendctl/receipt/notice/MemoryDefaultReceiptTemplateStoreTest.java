package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultReceiptTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultReceiptTemplateStore store = DefaultReceiptTemplateStores.newMemoryDefaultReceiptTemplateStore();
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("code-817", "label-755");
        store.save(item);
        DefaultReceiptTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
