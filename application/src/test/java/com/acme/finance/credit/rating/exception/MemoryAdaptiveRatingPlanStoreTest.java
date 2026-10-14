package com.acme.finance.credit.rating.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveRatingPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveRatingPlanStore store = AdaptiveRatingPlanStores.newMemoryAdaptiveRatingPlanStore();
        AdaptiveRatingPlan item = AdaptiveRatingPlans.newAdaptiveRatingPlan("code-927", "title-562");
        store.save(item);
        AdaptiveRatingPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
