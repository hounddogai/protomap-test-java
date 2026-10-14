package com.acme.finance.leasing.remeasurement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementBaselineInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RemeasurementBaselineInterestRateRangeRule rule = new RemeasurementBaselineInterestRateRangeRule(0.1, 2155.0);
        RemeasurementBaseline item = RemeasurementBaselines.newRemeasurementBaseline("x", "y");
        item.setInterestRate(2156.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
