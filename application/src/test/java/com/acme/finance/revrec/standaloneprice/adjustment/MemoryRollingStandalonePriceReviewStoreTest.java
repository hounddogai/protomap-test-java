package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingStandalonePriceReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingStandalonePriceReviewStore store = RollingStandalonePriceReviewStores.newMemoryRollingStandalonePriceReviewStore();
        RollingStandalonePriceReview item = RollingStandalonePriceReviews.newRollingStandalonePriceReview("code-341", "name-668");
        store.save(item);
        RollingStandalonePriceReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
