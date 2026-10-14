package com.acme.finance.investor.allocation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyAllocationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyAllocationSnapshotStore store = LegacyAllocationSnapshotStores.newMemoryLegacyAllocationSnapshotStore();
        LegacyAllocationSnapshot item = LegacyAllocationSnapshots.newLegacyAllocationSnapshot("code-55", "title-438");
        store.save(item);
        LegacyAllocationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
