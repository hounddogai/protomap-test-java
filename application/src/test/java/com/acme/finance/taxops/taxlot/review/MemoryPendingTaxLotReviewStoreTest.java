package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingTaxLotReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingTaxLotReviewStore store = PendingTaxLotReviewStores.newMemoryPendingTaxLotReviewStore();
        PendingTaxLotReview item = PendingTaxLotReviews.newPendingTaxLotReview("code-706", "name-82");
        store.save(item);
        PendingTaxLotReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
