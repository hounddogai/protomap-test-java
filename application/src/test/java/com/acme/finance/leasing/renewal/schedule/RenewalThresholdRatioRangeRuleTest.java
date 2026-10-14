package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalThresholdRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RenewalThresholdRatioRangeRule rule = new RenewalThresholdRatioRangeRule(5.6, 3625.7);
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("x", "y");
        item.setRatio(3627.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
