package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanReviewStore store = HeadcountPlanReviewStores.newMemoryHeadcountPlanReviewStore();
        HeadcountPlanReview item = HeadcountPlanReviews.newHeadcountPlanReview("code-653", "title-439");
        store.save(item);
        HeadcountPlanReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
