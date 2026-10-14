package com.acme.finance.fpna.headcountplan.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPendingHeadcountPlanCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        PendingHeadcountPlanCheckpointStore store = PendingHeadcountPlanCheckpointStores.newMemoryPendingHeadcountPlanCheckpointStore();
        PendingHeadcountPlanCheckpoint item = PendingHeadcountPlanCheckpoints.newPendingHeadcountPlanCheckpoint("code-67", "title-851");
        store.save(item);
        PendingHeadcountPlanCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
