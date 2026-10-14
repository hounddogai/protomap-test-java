package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptReviewStore store = ReceiptReviewStores.newMemoryReceiptReviewStore();
        ReceiptReview item = ReceiptReviews.newReceiptReview("code-214", "title-340");
        store.save(item);
        ReceiptReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
