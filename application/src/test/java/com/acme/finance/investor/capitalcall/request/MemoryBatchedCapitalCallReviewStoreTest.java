package com.acme.finance.investor.capitalcall.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedCapitalCallReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedCapitalCallReviewStore store = BatchedCapitalCallReviewStores.newMemoryBatchedCapitalCallReviewStore();
        BatchedCapitalCallReview item = BatchedCapitalCallReviews.newBatchedCapitalCallReview("code-191", "title-327");
        store.save(item);
        BatchedCapitalCallReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
