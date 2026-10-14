package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPeriodCloseScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PeriodCloseScoreStore store = PeriodCloseScoreStores.newMemoryPeriodCloseScoreStore();
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("code-53", "name-339");
        store.save(item);
        PeriodCloseScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
