package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        BatchedReconciliationPlanRequiredCategoryRule rule = new BatchedReconciliationPlanRequiredCategoryRule("batched reconciliation plan needs an entry");
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
