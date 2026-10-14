package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallReviewStore store = CapitalCallReviewStores.newMemoryCapitalCallReviewStore();
        CapitalCallReview item = CapitalCallReviews.newCapitalCallReview("code-191", "title-586");
        store.save(item);
        CapitalCallReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
