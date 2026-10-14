package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalThresholdStore store = JournalThresholdStores.newMemoryJournalThresholdStore();
        JournalThreshold item = JournalThresholds.newJournalThreshold("code-706", "title-146");
        store.save(item);
        JournalThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
