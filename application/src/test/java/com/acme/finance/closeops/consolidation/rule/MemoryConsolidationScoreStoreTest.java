package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationScoreStore store = ConsolidationScoreStores.newMemoryConsolidationScoreStore();
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("code-522", "name-548");
        store.save(item);
        ConsolidationScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
