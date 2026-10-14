package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionDigestStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionDigestStore store = PlanVersionDigestStores.newMemoryPlanVersionDigestStore();
        PlanVersionDigest item = PlanVersionDigests.newPlanVersionDigest("code-551", "title-667");
        store.save(item);
        PlanVersionDigest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
