package com.acme.finance.fpna.variance.variancedraft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVarianceReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        VarianceReviewStore store = VarianceReviewStores.newMemoryVarianceReviewStore();
        VarianceReview item = VarianceReviews.newVarianceReview("code-188", "name-827");
        store.save(item);
        VarianceReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
