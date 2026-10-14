package com.acme.finance.credit.rating.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalRatingForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalRatingForecastStore store = GlobalRatingForecastStores.newMemoryGlobalRatingForecastStore();
        GlobalRatingForecast item = GlobalRatingForecasts.newGlobalRatingForecast("code-752", "label-576");
        store.save(item);
        GlobalRatingForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
