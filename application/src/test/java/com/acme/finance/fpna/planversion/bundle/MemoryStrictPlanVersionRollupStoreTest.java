package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictPlanVersionRollupStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictPlanVersionRollupStore store = StrictPlanVersionRollupStores.newMemoryStrictPlanVersionRollupStore();
        StrictPlanVersionRollup item = StrictPlanVersionRollups.newStrictPlanVersionRollup("code-709", "label-575");
        store.save(item);
        StrictPlanVersionRollup found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
