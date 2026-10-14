package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptMappingStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptMappingStore store = ReceiptMappingStores.newMemoryReceiptMappingStore();
        ReceiptMapping item = ReceiptMappings.newReceiptMapping("code-938", "label-491");
        store.save(item);
        ReceiptMapping found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
