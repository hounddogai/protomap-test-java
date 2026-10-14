package com.acme.finance.cashmgmt.pool.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPoolReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PoolReviewStore store = PoolReviewStores.newMemoryPoolReviewStore();
        PoolReview item = PoolReviews.newPoolReview("code-197", "name-699");
        store.save(item);
        PoolReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
