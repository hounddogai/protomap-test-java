package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryWithholdingReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        WithholdingReviewStore store = WithholdingReviewStores.newMemoryWithholdingReviewStore();
        WithholdingReview item = WithholdingReviews.newWithholdingReview("code-368", "label-130");
        store.save(item);
        WithholdingReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
