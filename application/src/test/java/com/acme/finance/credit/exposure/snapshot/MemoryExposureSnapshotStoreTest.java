package com.acme.finance.credit.exposure.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryExposureSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        ExposureSnapshotStore store = ExposureSnapshotStores.newMemoryExposureSnapshotStore();
        ExposureSnapshot item = ExposureSnapshots.newExposureSnapshot("code-545", "name-533");
        store.save(item);
        ExposureSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
