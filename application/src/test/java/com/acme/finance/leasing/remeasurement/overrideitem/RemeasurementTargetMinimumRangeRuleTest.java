package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementTargetMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        RemeasurementTargetMinimumRangeRule rule = new RemeasurementTargetMinimumRangeRule(7.3, 639.5);
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("x", "y");
        item.setMinimum(641.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
