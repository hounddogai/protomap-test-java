package com.acme.finance.cashmgmt.sweep.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySweepReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        SweepReviewStore store = SweepReviewStores.newMemorySweepReviewStore();
        SweepReview item = SweepReviews.newSweepReview("code-941", "title-866");
        store.save(item);
        SweepReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
