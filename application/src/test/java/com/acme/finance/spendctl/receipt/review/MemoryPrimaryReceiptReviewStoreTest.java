package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryReceiptReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryReceiptReviewStore store = PrimaryReceiptReviewStores.newMemoryPrimaryReceiptReviewStore();
        PrimaryReceiptReview item = PrimaryReceiptReviews.newPrimaryReceiptReview("code-520", "label-135");
        store.save(item);
        PrimaryReceiptReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
