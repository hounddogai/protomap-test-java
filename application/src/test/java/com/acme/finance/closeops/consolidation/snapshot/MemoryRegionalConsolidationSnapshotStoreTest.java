package com.acme.finance.closeops.consolidation.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalConsolidationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalConsolidationSnapshotStore store = RegionalConsolidationSnapshotStores.newMemoryRegionalConsolidationSnapshotStore();
        RegionalConsolidationSnapshot item = RegionalConsolidationSnapshots.newRegionalConsolidationSnapshot("code-172", "name-651");
        store.save(item);
        RegionalConsolidationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
