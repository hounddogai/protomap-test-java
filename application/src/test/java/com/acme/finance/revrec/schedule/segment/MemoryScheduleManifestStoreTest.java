package com.acme.finance.revrec.schedule.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduleManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduleManifestStore store = ScheduleManifestStores.newMemoryScheduleManifestStore();
        ScheduleManifest item = ScheduleManifests.newScheduleManifest("code-770", "title-468");
        store.save(item);
        ScheduleManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
