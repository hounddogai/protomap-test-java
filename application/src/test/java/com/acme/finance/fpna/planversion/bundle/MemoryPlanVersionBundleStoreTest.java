package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPlanVersionBundleStoreTest {
    @Test
    void findsWhatItSaved() {
        PlanVersionBundleStore store = PlanVersionBundleStores.newMemoryPlanVersionBundleStore();
        PlanVersionBundle item = PlanVersionBundles.newPlanVersionBundle("code-504", "label-274");
        store.save(item);
        PlanVersionBundle found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
