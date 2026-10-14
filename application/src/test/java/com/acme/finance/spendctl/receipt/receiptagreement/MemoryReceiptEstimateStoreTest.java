package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptEstimateStore store = ReceiptEstimateStores.newMemoryReceiptEstimateStore();
        ReceiptEstimate item = ReceiptEstimates.newReceiptEstimate("code-769", "title-186");
        store.save(item);
        ReceiptEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
