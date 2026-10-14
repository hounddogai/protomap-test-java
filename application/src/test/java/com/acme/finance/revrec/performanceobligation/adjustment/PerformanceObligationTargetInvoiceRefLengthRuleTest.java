package com.acme.finance.revrec.performanceobligation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationTargetInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        PerformanceObligationTargetInvoiceRefLengthRule rule = new PerformanceObligationTargetInvoiceRefLengthRule(3600);
        PerformanceObligationTarget item = PerformanceObligationTargets.newPerformanceObligationTarget("x", "y");
        item.setInvoiceRef("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
