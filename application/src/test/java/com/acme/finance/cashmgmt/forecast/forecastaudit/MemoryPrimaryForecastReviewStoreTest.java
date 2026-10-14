package com.acme.finance.cashmgmt.forecast.forecastaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryForecastReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryForecastReviewStore store = PrimaryForecastReviewStores.newMemoryPrimaryForecastReviewStore();
        PrimaryForecastReview item = PrimaryForecastReviews.newPrimaryForecastReview("code-118", "title-543");
        store.save(item);
        PrimaryForecastReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
