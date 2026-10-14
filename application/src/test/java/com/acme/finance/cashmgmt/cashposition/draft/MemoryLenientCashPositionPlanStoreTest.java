package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientCashPositionPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientCashPositionPlanStore store = LenientCashPositionPlanStores.newMemoryLenientCashPositionPlanStore();
        LenientCashPositionPlan item = LenientCashPositionPlans.newLenientCashPositionPlan("code-850", "title-370");
        store.save(item);
        LenientCashPositionPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
