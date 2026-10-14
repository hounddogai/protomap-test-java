package com.acme.finance.investor.nav.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryNavReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        NavReviewStore store = NavReviewStores.newMemoryNavReviewStore();
        NavReview item = NavReviews.newNavReview("code-197", "name-175");
        store.save(item);
        NavReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
