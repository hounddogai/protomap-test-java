package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BillingPlanTest {
    @Test
    void startsInRequested() {
        BillingPlan item = BillingPlans.newBillingPlan("code-531", "label-189");
        assertEquals(BillingPlanStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        BillingPlan item = BillingPlans.newBillingPlan("code-531", "label-189");
        try {
            item.moveTo(BillingPlanStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BillingPlanStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BillingPlan item = BillingPlans.newBillingPlan("code-531", "label-189");
        item.setStatus(BillingPlanStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BillingPlanStatus.REQUESTED), "move");
    }
}
