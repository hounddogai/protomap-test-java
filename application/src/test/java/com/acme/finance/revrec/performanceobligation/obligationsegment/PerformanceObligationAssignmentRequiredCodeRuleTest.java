package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PerformanceObligationAssignmentRequiredCodeRule rule = new PerformanceObligationAssignmentRequiredCodeRule(
                "performance obligation assignment needs this field");
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
