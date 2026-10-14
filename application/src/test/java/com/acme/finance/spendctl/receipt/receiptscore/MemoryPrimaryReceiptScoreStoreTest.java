package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryReceiptScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryReceiptScoreStore store = PrimaryReceiptScoreStores.newMemoryPrimaryReceiptScoreStore();
        PrimaryReceiptScore item = PrimaryReceiptScores.newPrimaryReceiptScore("code-751", "label-589");
        store.save(item);
        PrimaryReceiptScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
