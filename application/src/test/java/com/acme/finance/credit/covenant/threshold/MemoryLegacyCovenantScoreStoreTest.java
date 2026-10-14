package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyCovenantScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyCovenantScoreStore store = LegacyCovenantScoreStores.newMemoryLegacyCovenantScoreStore();
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("code-793", "name-997");
        store.save(item);
        LegacyCovenantScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
