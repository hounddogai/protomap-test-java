package com.acme.finance.spendctl.policybreach.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PolicyBreachPlanInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        PolicyBreachPlanInvoiceRefLengthRule rule = new PolicyBreachPlanInvoiceRefLengthRule(16);
        PolicyBreachPlan item = PolicyBreachPlans.newPolicyBreachPlan("x", "y");
        item.setInvoiceRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
