package com.acme.finance.revrec.schedule.item;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTieredScheduleMilestoneStoreTest {
    @Test
    void findsWhatItSaved() {
        TieredScheduleMilestoneStore store = TieredScheduleMilestoneStores.newMemoryTieredScheduleMilestoneStore();
        TieredScheduleMilestone item = TieredScheduleMilestones.newTieredScheduleMilestone("code-215", "label-860");
        store.save(item);
        TieredScheduleMilestone found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
