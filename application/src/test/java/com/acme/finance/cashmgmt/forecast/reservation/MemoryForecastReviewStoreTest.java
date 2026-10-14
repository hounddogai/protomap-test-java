package com.acme.finance.cashmgmt.forecast.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryForecastReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        ForecastReviewStore store = ForecastReviewStores.newMemoryForecastReviewStore();
        ForecastReview item = ForecastReviews.newForecastReview("code-262", "label-384");
        store.save(item);
        ForecastReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
