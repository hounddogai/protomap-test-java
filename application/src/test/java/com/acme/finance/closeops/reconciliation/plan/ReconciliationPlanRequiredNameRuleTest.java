package com.acme.finance.closeops.reconciliation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationPlanRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ReconciliationPlanRequiredNameRule rule = new ReconciliationPlanRequiredNameRule("reconciliation plan needs this field");
        ReconciliationPlan item = ReconciliationPlans.newReconciliationPlan("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
