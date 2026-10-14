package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        PerformanceObligationAssignmentRegionLengthRule rule = new PerformanceObligationAssignmentRegionLengthRule(16);
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("x", "y");
        item.setRegion("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
