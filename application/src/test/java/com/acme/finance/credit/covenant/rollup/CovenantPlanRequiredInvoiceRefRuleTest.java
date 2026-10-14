package com.acme.finance.credit.covenant.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantPlanRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        CovenantPlanRequiredInvoiceRefRule rule = new CovenantPlanRequiredInvoiceRefRule("covenant plan needs this field");
        CovenantPlan item = CovenantPlans.newCovenantPlan("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
