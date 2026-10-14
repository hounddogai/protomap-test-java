package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCovenantCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        CovenantCheckpointStore store = CovenantCheckpointStores.newMemoryCovenantCheckpointStore();
        CovenantCheckpoint item = CovenantCheckpoints.newCovenantCheckpoint("code-979", "name-718");
        store.save(item);
        CovenantCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
