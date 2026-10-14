package com.acme.finance.cashmgmt.cashposition.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCashPositionReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        CashPositionReviewStore store = CashPositionReviewStores.newMemoryCashPositionReviewStore();
        CashPositionReview item = CashPositionReviews.newCashPositionReview("code-722", "title-592");
        store.save(item);
        CashPositionReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
