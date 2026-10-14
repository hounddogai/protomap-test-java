package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultScheduleMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultScheduleMilestoneStore store = DefaultScheduleMilestoneStores.newMemoryDefaultScheduleMilestoneStore();
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("code-350", "label-486");
        store.save(item);
        DefaultScheduleMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
