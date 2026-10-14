package com.acme.finance.spendctl.receipt.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedReceiptScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedReceiptScoreStore store = CappedReceiptScoreStores.newMemoryCappedReceiptScoreStore();
        CappedReceiptScore item = CappedReceiptScores.newCappedReceiptScore("code-651", "name-398");
        store.save(item);
        CappedReceiptScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
