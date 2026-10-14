package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictTaxReturnReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictTaxReturnReviewStore store = StrictTaxReturnReviewStores.newMemoryStrictTaxReturnReviewStore();
        StrictTaxReturnReview item = StrictTaxReturnReviews.newStrictTaxReturnReview("code-781", "title-494");
        store.save(item);
        StrictTaxReturnReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
