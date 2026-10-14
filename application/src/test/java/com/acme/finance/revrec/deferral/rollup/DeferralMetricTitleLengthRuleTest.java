package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralMetricTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DeferralMetricTitleLengthRule rule = new DeferralMetricTitleLengthRule(64);
        DeferralMetric item = DeferralMetrics.newDeferralMetric("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
