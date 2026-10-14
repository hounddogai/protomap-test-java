package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionScoreStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionScoreStore store = PlanVersionScoreStores.newMemoryPlanVersionScoreStore();
        PlanVersionScore item = PlanVersionScores.newPlanVersionScore("code-333", "label-617");
        store.save(item);
        PlanVersionScore found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
