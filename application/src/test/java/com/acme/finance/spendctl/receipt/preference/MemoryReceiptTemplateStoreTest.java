package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptTemplateStore store = ReceiptTemplateStores.newMemoryReceiptTemplateStore();
        ReceiptTemplate item = ReceiptTemplates.newReceiptTemplate("code-171", "label-434");
        store.save(item);
        ReceiptTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
