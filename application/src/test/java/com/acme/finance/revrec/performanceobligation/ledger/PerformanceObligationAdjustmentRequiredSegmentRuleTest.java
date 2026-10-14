package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        PerformanceObligationAdjustmentRequiredSegmentRule rule = new PerformanceObligationAdjustmentRequiredSegmentRule(
                "performance obligation adjustment needs this field");
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
