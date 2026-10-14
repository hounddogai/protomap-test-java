package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingPlanStore store = RatingPlanStores.newMemoryRatingPlanStore();
        RatingPlan item = RatingPlans.newRatingPlan("code-674", "label-34");
        store.save(item);
        RatingPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
