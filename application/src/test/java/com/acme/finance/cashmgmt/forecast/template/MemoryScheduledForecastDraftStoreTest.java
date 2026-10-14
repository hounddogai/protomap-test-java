package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledForecastDraftStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledForecastDraftStore store = ScheduledForecastDraftStores.newMemoryScheduledForecastDraftStore();
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("code-920", "name-986");
        store.save(item);
        ScheduledForecastDraft found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
