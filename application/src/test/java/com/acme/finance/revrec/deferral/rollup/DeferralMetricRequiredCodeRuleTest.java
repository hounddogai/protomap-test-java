package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DeferralMetricRequiredCodeRule rule = new DeferralMetricRequiredCodeRule("deferral metric needs an entry");
        DeferralMetric item = DeferralMetrics.newDeferralMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
