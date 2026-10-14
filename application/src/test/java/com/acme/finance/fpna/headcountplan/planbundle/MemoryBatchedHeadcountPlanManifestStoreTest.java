package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedHeadcountPlanManifestStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedHeadcountPlanManifestStore store = BatchedHeadcountPlanManifestStores.newMemoryBatchedHeadcountPlanManifestStore();
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("code-363", "label-627");
        store.save(item);
        BatchedHeadcountPlanManifest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
