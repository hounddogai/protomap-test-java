package com.acme.finance.cashmgmt.forecast.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultForecastReviewStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultForecastReviewStore store = DefaultForecastReviewStores.newMemoryDefaultForecastReviewStore();
        DefaultForecastReview item = DefaultForecastReviews.newDefaultForecastReview("code-4", "title-632");
        store.save(item);
        DefaultForecastReview found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
