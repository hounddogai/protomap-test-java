package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryRatingPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryRatingPlanStore store = PrimaryRatingPlanStores.newMemoryPrimaryRatingPlanStore();
        PrimaryRatingPlan item = PrimaryRatingPlans.newPrimaryRatingPlan("code-103", "label-477");
        store.save(item);
        PrimaryRatingPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
