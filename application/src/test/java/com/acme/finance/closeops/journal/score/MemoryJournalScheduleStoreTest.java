package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryJournalScheduleStoreTest {
    @Test
    void findsWhatItSaved() {
        JournalScheduleStore store = JournalScheduleStores.newMemoryJournalScheduleStore();
        JournalSchedule item = JournalSchedules.newJournalSchedule("code-978", "label-548");
        store.save(item);
        JournalSchedule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
