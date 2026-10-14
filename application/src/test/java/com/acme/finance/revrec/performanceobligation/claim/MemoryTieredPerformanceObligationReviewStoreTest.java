package com.acme.finance.revrec.performanceobligation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredPerformanceObligationReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredPerformanceObligationReviewStore store = TieredPerformanceObligationReviewStores.newMemoryTieredPerformanceObligationReviewStore();
        TieredPerformanceObligationReview item = TieredPerformanceObligationReviews.newTieredPerformanceObligationReview("code-550", "title-598");
        store.save(item);
        TieredPerformanceObligationReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
