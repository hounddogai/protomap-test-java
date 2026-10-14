package com.acme.finance.investor.capitalcall.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCapitalCallCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        CapitalCallCheckpointStore store = CapitalCallCheckpointStores.newMemoryCapitalCallCheckpointStore();
        CapitalCallCheckpoint item = CapitalCallCheckpoints.newCapitalCallCheckpoint("code-437", "label-207");
        store.save(item);
        CapitalCallCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
