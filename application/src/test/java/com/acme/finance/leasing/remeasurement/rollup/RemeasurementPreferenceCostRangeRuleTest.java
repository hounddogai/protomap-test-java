package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementPreferenceCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        RemeasurementPreferenceCostRangeRule rule = new RemeasurementPreferenceCostRangeRule(3.4, 1067.1);
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("x", "y");
        item.setCost(1068.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
