package com.acme.finance.closeops.consolidation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryConsolidationSnapshotStoreTest {
    @Test
    void findsWhatItSaved() {
        ConsolidationSnapshotStore store = ConsolidationSnapshotStores.newMemoryConsolidationSnapshotStore();
        ConsolidationSnapshot item = ConsolidationSnapshots.newConsolidationSnapshot("code-854", "label-992");
        store.save(item);
        ConsolidationSnapshot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
