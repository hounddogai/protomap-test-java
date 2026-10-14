package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledExposureSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledExposureSnapshotStore store = ScheduledExposureSnapshotStores.newMemoryScheduledExposureSnapshotStore();
        ScheduledExposureSnapshot item = ScheduledExposureSnapshots.newScheduledExposureSnapshot("code-810", "title-226");
        store.save(item);
        ScheduledExposureSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
