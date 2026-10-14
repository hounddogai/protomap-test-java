package com.acme.finance.taxops.filing.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryGlobalFilingForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        GlobalFilingForecastStore store = GlobalFilingForecastStores.newMemoryGlobalFilingForecastStore();
        GlobalFilingForecast item = GlobalFilingForecasts.newGlobalFilingForecast("code-828", "title-420");
        store.save(item);
        GlobalFilingForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
