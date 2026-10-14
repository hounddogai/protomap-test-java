package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalEstimateStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalEstimateStore store = JournalEstimateStores.newMemoryJournalEstimateStore();
        JournalEstimate item = JournalEstimates.newJournalEstimate("code-269", "name-643");
        store.save(item);
        JournalEstimate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
