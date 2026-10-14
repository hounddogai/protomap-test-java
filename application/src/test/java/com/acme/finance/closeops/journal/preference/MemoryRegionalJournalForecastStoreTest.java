package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalJournalForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalJournalForecastStore store = RegionalJournalForecastStores.newMemoryRegionalJournalForecastStore();
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("code-325", "title-855");
        store.save(item);
        RegionalJournalForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
