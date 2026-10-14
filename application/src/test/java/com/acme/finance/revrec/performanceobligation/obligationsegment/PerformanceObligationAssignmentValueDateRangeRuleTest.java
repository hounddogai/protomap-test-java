package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        PerformanceObligationAssignmentValueDateRangeRule rule = new PerformanceObligationAssignmentValueDateRangeRule(32, 64);
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("x", "y");
        item.setValueDate(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
