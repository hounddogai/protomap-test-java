package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultSpendLimitReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultSpendLimitReviewStore store = DefaultSpendLimitReviewStores.newMemoryDefaultSpendLimitReviewStore();
        DefaultSpendLimitReview item = DefaultSpendLimitReviews.newDefaultSpendLimitReview("code-611", "name-605");
        store.save(item);
        DefaultSpendLimitReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
