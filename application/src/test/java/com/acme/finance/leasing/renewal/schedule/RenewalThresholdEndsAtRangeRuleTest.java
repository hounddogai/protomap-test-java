package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalThresholdEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        RenewalThresholdEndsAtRangeRule rule = new RenewalThresholdEndsAtRangeRule(64, 86400);
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("x", "y");
        item.setEndsAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
