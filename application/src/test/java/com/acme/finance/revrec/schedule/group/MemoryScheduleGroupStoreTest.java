package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleGroupStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleGroupStore store = ScheduleGroupStores.newMemoryScheduleGroupStore();
        ScheduleGroup item = ScheduleGroups.newScheduleGroup("code-51", "label-230");
        store.save(item);
        ScheduleGroup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
