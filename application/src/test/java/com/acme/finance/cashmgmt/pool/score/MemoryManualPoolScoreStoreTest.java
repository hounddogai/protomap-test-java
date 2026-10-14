package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryManualPoolScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ManualPoolScoreStore store = ManualPoolScoreStores.newMemoryManualPoolScoreStore();
        ManualPoolScore item = ManualPoolScores.newManualPoolScore("code-289", "title-89");
        store.save(item);
        ManualPoolScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
