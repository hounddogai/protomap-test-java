package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictPerformanceObligationCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictPerformanceObligationCheckpointStore store = StrictPerformanceObligationCheckpointStores.newMemoryStrictPerformanceObligationCheckpointStore();
        StrictPerformanceObligationCheckpoint item = StrictPerformanceObligationCheckpoints.newStrictPerformanceObligationCheckpoint("code-671", "title-146");
        store.save(item);
        StrictPerformanceObligationCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
