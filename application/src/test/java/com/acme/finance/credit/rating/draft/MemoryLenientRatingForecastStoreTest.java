package com.acme.finance.credit.rating.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientRatingForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientRatingForecastStore store = LenientRatingForecastStores.newMemoryLenientRatingForecastStore();
        LenientRatingForecast item = LenientRatingForecasts.newLenientRatingForecast("code-623", "title-639");
        store.save(item);
        LenientRatingForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
