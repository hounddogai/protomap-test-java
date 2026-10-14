package com.acme.finance.investor.distribution.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionReviewStore store = DistributionReviewStores.newMemoryDistributionReviewStore();
        DistributionReview item = DistributionReviews.newDistributionReview("code-203", "title-412");
        store.save(item);
        DistributionReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
