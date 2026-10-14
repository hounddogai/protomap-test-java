package com.acme.finance.cashmgmt.sweep.sweepcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredSweepReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredSweepReviewStore store = TieredSweepReviewStores.newMemoryTieredSweepReviewStore();
        TieredSweepReview item = TieredSweepReviews.newTieredSweepReview("code-866", "name-645");
        store.save(item);
        TieredSweepReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
