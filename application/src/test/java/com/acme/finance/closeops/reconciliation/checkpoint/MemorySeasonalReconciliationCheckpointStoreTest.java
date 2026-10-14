package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalReconciliationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalReconciliationCheckpointStore store = SeasonalReconciliationCheckpointStores.newMemorySeasonalReconciliationCheckpointStore();
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("code-699", "name-696");
        store.save(item);
        SeasonalReconciliationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
