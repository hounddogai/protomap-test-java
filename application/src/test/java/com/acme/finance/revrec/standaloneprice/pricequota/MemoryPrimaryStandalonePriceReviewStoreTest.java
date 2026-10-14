package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryStandalonePriceReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryStandalonePriceReviewStore store = PrimaryStandalonePriceReviewStores.newMemoryPrimaryStandalonePriceReviewStore();
        PrimaryStandalonePriceReview item = PrimaryStandalonePriceReviews.newPrimaryStandalonePriceReview("code-619", "label-163");
        store.save(item);
        PrimaryStandalonePriceReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
