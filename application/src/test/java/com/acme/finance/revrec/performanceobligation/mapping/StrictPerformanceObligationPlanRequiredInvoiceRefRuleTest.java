package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictPerformanceObligationPlanRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        StrictPerformanceObligationPlanRequiredInvoiceRefRule rule = new StrictPerformanceObligationPlanRequiredInvoiceRefRule(
                "strict performance obligation plan needs this field");
        StrictPerformanceObligationPlan item = StrictPerformanceObligationPlans.newStrictPerformanceObligationPlan("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
