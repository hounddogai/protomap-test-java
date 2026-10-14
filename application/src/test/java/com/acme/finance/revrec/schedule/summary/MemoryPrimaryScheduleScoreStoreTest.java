package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryScheduleScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryScheduleScoreStore store = PrimaryScheduleScoreStores.newMemoryPrimaryScheduleScoreStore();
        PrimaryScheduleScore item = PrimaryScheduleScores.newPrimaryScheduleScore("code-535", "name-817");
        store.save(item);
        PrimaryScheduleScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
