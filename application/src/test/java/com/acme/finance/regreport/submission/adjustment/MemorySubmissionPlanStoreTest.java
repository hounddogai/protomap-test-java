package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionPlanStore store = SubmissionPlanStores.newMemorySubmissionPlanStore();
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("code-826", "label-689");
        store.save(item);
        SubmissionPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
