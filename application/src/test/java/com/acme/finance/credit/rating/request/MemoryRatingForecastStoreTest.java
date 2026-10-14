package com.acme.finance.credit.rating.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingForecastStore store = RatingForecastStores.newMemoryRatingForecastStore();
        RatingForecast item = RatingForecasts.newRatingForecast("code-535", "label-14");
        store.save(item);
        RatingForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
