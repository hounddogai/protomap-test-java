package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        PerformanceObligationAssignmentTaxRateRangeRule rule = new PerformanceObligationAssignmentTaxRateRangeRule(1.3, 2608.8);
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("x", "y");
        item.setTaxRate(2610.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
