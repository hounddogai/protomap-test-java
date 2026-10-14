package com.acme.finance.fpna.planversion.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionRollupStore store = PlanVersionRollupStores.newMemoryPlanVersionRollupStore();
        PlanVersionRollup item = PlanVersionRollups.newPlanVersionRollup("code-726", "title-106");
        store.save(item);
        PlanVersionRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
