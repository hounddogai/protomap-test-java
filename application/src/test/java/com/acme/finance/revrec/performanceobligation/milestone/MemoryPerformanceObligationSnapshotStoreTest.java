package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPerformanceObligationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        PerformanceObligationSnapshotStore store = PerformanceObligationSnapshotStores.newMemoryPerformanceObligationSnapshotStore();
        PerformanceObligationSnapshot item = PerformanceObligationSnapshots.newPerformanceObligationSnapshot("code-236", "title-495");
        store.save(item);
        PerformanceObligationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
