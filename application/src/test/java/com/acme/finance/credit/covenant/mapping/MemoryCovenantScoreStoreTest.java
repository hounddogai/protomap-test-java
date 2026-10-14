package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantScoreStore store = CovenantScoreStores.newMemoryCovenantScoreStore();
        CovenantScore item = CovenantScores.newCovenantScore("code-510", "name-746");
        store.save(item);
        CovenantScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
