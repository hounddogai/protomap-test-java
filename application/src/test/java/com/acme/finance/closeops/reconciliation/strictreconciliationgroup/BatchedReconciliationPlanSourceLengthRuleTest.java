package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        BatchedReconciliationPlanSourceLengthRule rule = new BatchedReconciliationPlanSourceLengthRule(80);
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("x", "y");
        item.setSource("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
