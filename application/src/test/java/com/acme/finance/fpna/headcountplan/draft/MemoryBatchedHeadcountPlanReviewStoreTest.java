package com.acme.finance.fpna.headcountplan.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedHeadcountPlanReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedHeadcountPlanReviewStore store = BatchedHeadcountPlanReviewStores.newMemoryBatchedHeadcountPlanReviewStore();
        BatchedHeadcountPlanReview item = BatchedHeadcountPlanReviews.newBatchedHeadcountPlanReview("code-497", "title-958");
        store.save(item);
        BatchedHeadcountPlanReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
