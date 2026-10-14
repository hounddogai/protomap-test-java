package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryEliminationScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        EliminationScoreStore store = EliminationScoreStores.newMemoryEliminationScoreStore();
        EliminationScore item = EliminationScores.newEliminationScore("code-832", "title-518");
        store.save(item);
        EliminationScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
