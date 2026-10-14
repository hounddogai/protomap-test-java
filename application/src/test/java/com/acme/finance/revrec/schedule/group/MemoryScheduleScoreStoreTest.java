package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleScoreStore store = ScheduleScoreStores.newMemoryScheduleScoreStore();
        ScheduleScore item = ScheduleScores.newScheduleScore("code-272", "title-792");
        store.save(item);
        ScheduleScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
