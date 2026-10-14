package com.acme.finance.investor.distribution.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDistributionCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        DistributionCheckpointStore store = DistributionCheckpointStores.newMemoryDistributionCheckpointStore();
        DistributionCheckpoint item = DistributionCheckpoints.newDistributionCheckpoint("code-102", "label-436");
        store.save(item);
        DistributionCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
