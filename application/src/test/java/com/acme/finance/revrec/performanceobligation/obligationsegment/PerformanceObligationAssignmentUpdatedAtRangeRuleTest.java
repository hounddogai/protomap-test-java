package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        PerformanceObligationAssignmentUpdatedAtRangeRule rule = new PerformanceObligationAssignmentUpdatedAtRangeRule(32, 80);
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("x", "y");
        item.setUpdatedAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
