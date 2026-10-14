package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionWindowStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionWindowStore store = PlanVersionWindowStores.newMemoryPlanVersionWindowStore();
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("code-172", "name-583");
        store.save(item);
        PlanVersionWindow found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
