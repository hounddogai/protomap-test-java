package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionRequestStore store = PlanVersionRequestStores.newMemoryPlanVersionRequestStore();
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("code-507", "title-510");
        store.save(item);
        PlanVersionRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
