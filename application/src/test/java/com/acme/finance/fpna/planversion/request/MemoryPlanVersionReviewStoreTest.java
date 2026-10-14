package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionReviewStore store = PlanVersionReviewStores.newMemoryPlanVersionReviewStore();
        PlanVersionReview item = PlanVersionReviews.newPlanVersionReview("code-352", "title-253");
        store.save(item);
        PlanVersionReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
