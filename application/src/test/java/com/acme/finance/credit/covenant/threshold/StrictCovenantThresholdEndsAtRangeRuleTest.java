package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictCovenantThresholdEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        StrictCovenantThresholdEndsAtRangeRule rule = new StrictCovenantThresholdEndsAtRangeRule(16, 86400);
        StrictCovenantThreshold item = StrictCovenantThresholds.newStrictCovenantThreshold("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
