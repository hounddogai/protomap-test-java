package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DistributionTargetSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        DistributionTargetSummaryLengthRule rule = new DistributionTargetSummaryLengthRule(16);
        DistributionTarget item = DistributionTargets.newDistributionTarget("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
