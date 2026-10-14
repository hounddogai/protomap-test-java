package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalJournalForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalJournalForecastStore store = SeasonalJournalForecastStores.newMemorySeasonalJournalForecastStore();
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("code-776", "label-981");
        store.save(item);
        SeasonalJournalForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
