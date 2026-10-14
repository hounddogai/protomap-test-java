package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledReconciliationRequestBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ScheduledReconciliationRequestBudgetRangeRule rule = new ScheduledReconciliationRequestBudgetRangeRule(9.2, 3808.3);
        ScheduledReconciliationRequest item = ScheduledReconciliationRequests.newScheduledReconciliationRequest("x", "y");
        item.setBudget(3809.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
