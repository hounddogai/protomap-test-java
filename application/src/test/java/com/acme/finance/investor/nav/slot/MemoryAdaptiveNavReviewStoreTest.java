package com.acme.finance.investor.nav.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveNavReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveNavReviewStore store = AdaptiveNavReviewStores.newMemoryAdaptiveNavReviewStore();
        AdaptiveNavReview item = AdaptiveNavReviews.newAdaptiveNavReview("code-780", "label-361");
        store.save(item);
        AdaptiveNavReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
