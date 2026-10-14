package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        BatchedReconciliationPlanTitleLengthRule rule = new BatchedReconciliationPlanTitleLengthRule(86400);
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
