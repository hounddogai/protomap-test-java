package com.acme.finance.spendctl.policybreach.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalPolicyBreachReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalPolicyBreachReviewStore store = SeasonalPolicyBreachReviewStores.newMemorySeasonalPolicyBreachReviewStore();
        SeasonalPolicyBreachReview item = SeasonalPolicyBreachReviews.newSeasonalPolicyBreachReview("code-104", "title-419");
        store.save(item);
        SeasonalPolicyBreachReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
