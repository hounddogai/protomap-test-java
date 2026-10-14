package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStandalonePriceSummaryStoreTest {
    @Test
    void findsWhatItSaved() {
        StandalonePriceSummaryStore store = StandalonePriceSummaryStores.newMemoryStandalonePriceSummaryStore();
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("code-536", "name-946");
        store.save(item);
        StandalonePriceSummary found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
