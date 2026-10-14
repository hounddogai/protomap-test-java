package com.acme.finance.revrec.performanceobligation.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PerformanceObligationAdjustmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        PerformanceObligationAdjustmentRequiredLabelRule rule = new PerformanceObligationAdjustmentRequiredLabelRule("performance obligation adjustment needs a value");
        PerformanceObligationAdjustment item = PerformanceObligationAdjustments.newPerformanceObligationAdjustment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
