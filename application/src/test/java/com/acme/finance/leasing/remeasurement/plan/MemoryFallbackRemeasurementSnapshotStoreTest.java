package com.acme.finance.leasing.remeasurement.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryFallbackRemeasurementSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        FallbackRemeasurementSnapshotStore store = FallbackRemeasurementSnapshotStores.newMemoryFallbackRemeasurementSnapshotStore();
        FallbackRemeasurementSnapshot item = FallbackRemeasurementSnapshots.newFallbackRemeasurementSnapshot("code-103", "title-796");
        store.save(item);
        FallbackRemeasurementSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
