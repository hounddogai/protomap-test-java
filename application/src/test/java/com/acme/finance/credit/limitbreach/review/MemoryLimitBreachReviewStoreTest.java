package com.acme.finance.credit.limitbreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLimitBreachReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        LimitBreachReviewStore store = LimitBreachReviewStores.newMemoryLimitBreachReviewStore();
        LimitBreachReview item = LimitBreachReviews.newLimitBreachReview("code-728", "label-444");
        store.save(item);
        LimitBreachReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
