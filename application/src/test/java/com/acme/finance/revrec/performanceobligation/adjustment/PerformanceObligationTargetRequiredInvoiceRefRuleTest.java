package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTargetRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        PerformanceObligationTargetRequiredInvoiceRefRule rule = new PerformanceObligationTargetRequiredInvoiceRefRule("performance obligation target needs an entry");
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
