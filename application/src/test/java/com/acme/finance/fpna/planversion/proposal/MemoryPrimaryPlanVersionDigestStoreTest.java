package com.acme.finance.fpna.planversion.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryPlanVersionDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryPlanVersionDigestStore store = PrimaryPlanVersionDigestStores.newMemoryPrimaryPlanVersionDigestStore();
        PrimaryPlanVersionDigest item = PrimaryPlanVersionDigests.newPrimaryPlanVersionDigest("code-742", "label-48");
        store.save(item);
        PrimaryPlanVersionDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
