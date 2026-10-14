package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDeferralReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        DeferralReviewStore store = DeferralReviewStores.newMemoryDeferralReviewStore();
        DeferralReview item = DeferralReviews.newDeferralReview("code-680", "name-394");
        store.save(item);
        DeferralReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
