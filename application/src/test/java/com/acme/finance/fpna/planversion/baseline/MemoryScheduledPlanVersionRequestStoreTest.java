package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScheduledPlanVersionRequestStoreTest {
    @Test
    void findsWhatItSaved() {
        ScheduledPlanVersionRequestStore store = ScheduledPlanVersionRequestStores.newMemoryScheduledPlanVersionRequestStore();
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("code-614", "title-679");
        store.save(item);
        ScheduledPlanVersionRequest found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
