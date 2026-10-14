package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantPlanInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        CovenantPlanInvoiceRefLengthRule rule = new CovenantPlanInvoiceRefLengthRule(3600);
        CovenantPlan item = CovenantPlans.newCovenantPlan("x", "y");
        item.setInvoiceRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
