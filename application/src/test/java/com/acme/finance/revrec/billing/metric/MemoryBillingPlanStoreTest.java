package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBillingPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        BillingPlanStore store = BillingPlanStores.newMemoryBillingPlanStore();
        BillingPlan item = BillingPlans.newBillingPlan("code-531", "label-189");
        store.save(item);
        BillingPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
