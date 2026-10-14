package com.acme.finance.investor.distribution.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveDistributionCheckpointStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveDistributionCheckpointStore store = AdaptiveDistributionCheckpointStores.newMemoryAdaptiveDistributionCheckpointStore();
        AdaptiveDistributionCheckpoint item = AdaptiveDistributionCheckpoints.newAdaptiveDistributionCheckpoint("code-679", "title-471");
        store.save(item);
        AdaptiveDistributionCheckpoint found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
