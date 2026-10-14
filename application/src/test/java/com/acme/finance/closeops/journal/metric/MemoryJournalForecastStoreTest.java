package com.acme.finance.closeops.journal.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalForecastStore store = JournalForecastStores.newMemoryJournalForecastStore();
        JournalForecast item = JournalForecasts.newJournalForecast("code-349", "name-723");
        store.save(item);
        JournalForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
