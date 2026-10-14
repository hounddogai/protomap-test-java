package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualForecastDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualForecastDraftStore store = ManualForecastDraftStores.newMemoryManualForecastDraftStore();
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("code-280", "name-247");
        store.save(item);
        ManualForecastDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
