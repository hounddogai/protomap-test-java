package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleSnapshotStore store = ScheduleSnapshotStores.newMemoryScheduleSnapshotStore();
        ScheduleSnapshot item = ScheduleSnapshots.newScheduleSnapshot("code-271", "name-209");
        store.save(item);
        ScheduleSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
