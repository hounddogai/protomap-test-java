package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictFilingCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictFilingCheckpointStore store = StrictFilingCheckpointStores.newMemoryStrictFilingCheckpointStore();
        StrictFilingCheckpoint item = StrictFilingCheckpoints.newStrictFilingCheckpoint("code-369", "name-282");
        store.save(item);
        StrictFilingCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
