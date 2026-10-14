package com.acme.finance.revrec.schedule.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalScheduleCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalScheduleCheckpointStore store = RegionalScheduleCheckpointStores.newMemoryRegionalScheduleCheckpointStore();
        RegionalScheduleCheckpoint item = RegionalScheduleCheckpoints.newRegionalScheduleCheckpoint("code-883", "title-803");
        store.save(item);
        RegionalScheduleCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
