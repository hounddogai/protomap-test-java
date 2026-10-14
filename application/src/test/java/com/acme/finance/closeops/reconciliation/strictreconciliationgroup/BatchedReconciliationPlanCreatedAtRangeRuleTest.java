package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        BatchedReconciliationPlanCreatedAtRangeRule rule = new BatchedReconciliationPlanCreatedAtRangeRule(32, 80);
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("x", "y");
        item.setCreatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
