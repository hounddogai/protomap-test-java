package com.acme.finance.credit.exposure.exposuresnapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalExposureSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalExposureSnapshotStore store = RegionalExposureSnapshotStores.newMemoryRegionalExposureSnapshotStore();
        RegionalExposureSnapshot item = RegionalExposureSnapshots.newRegionalExposureSnapshot("code-710", "label-65");
        store.save(item);
        RegionalExposureSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
