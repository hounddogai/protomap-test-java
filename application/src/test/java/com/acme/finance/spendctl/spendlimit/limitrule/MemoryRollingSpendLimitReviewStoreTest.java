package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingSpendLimitReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingSpendLimitReviewStore store = RollingSpendLimitReviewStores.newMemoryRollingSpendLimitReviewStore();
        RollingSpendLimitReview item = RollingSpendLimitReviews.newRollingSpendLimitReview("code-654", "label-514");
        store.save(item);
        RollingSpendLimitReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
