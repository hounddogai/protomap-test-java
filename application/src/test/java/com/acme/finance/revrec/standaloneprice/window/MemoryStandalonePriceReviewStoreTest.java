package com.acme.finance.revrec.standaloneprice.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceReviewStore store = StandalonePriceReviewStores.newMemoryStandalonePriceReviewStore();
        StandalonePriceReview item = StandalonePriceReviews.newStandalonePriceReview("code-159", "label-392");
        store.save(item);
        StandalonePriceReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
