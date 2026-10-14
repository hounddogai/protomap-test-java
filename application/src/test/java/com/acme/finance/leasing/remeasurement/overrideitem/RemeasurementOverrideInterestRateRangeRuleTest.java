package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementOverrideInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        RemeasurementOverrideInterestRateRangeRule rule = new RemeasurementOverrideInterestRateRangeRule(9.5, 2312.3);
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("x", "y");
        item.setInterestRate(2313.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
