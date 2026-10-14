package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalScoreStore store = JournalScoreStores.newMemoryJournalScoreStore();
        JournalScore item = JournalScores.newJournalScore("code-671", "title-449");
        store.save(item);
        JournalScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
