package com.acme.finance.cashmgmt.sweep.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepThresholdInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        SweepThresholdInterestRateRangeRule rule = new SweepThresholdInterestRateRangeRule(1.9, 4659.4);
        SweepThreshold item = SweepThresholds.newSweepThreshold("x", "y");
        item.setInterestRate(4660.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
