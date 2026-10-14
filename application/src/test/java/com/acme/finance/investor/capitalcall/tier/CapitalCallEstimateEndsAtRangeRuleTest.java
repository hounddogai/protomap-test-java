package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallEstimateEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CapitalCallEstimateEndsAtRangeRule rule = new CapitalCallEstimateEndsAtRangeRule(64, 1000);
        CapitalCallEstimate item = CapitalCallEstimates.newCapitalCallEstimate("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
