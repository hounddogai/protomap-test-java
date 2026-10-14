package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySpendLimitReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        SpendLimitReviewStore store = SpendLimitReviewStores.newMemorySpendLimitReviewStore();
        SpendLimitReview item = SpendLimitReviews.newSpendLimitReview("code-185", "label-940");
        store.save(item);
        SpendLimitReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
