package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        BatchedReconciliationPlanCodeLengthRule rule = new BatchedReconciliationPlanCodeLengthRule(120);
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
