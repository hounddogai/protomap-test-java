package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementTargetExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        RemeasurementTargetExpiresAtRangeRule rule = new RemeasurementTargetExpiresAtRangeRule(80, 1000);
        RemeasurementTarget item = RemeasurementTargets.newRemeasurementTarget("x", "y");
        item.setExpiresAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
