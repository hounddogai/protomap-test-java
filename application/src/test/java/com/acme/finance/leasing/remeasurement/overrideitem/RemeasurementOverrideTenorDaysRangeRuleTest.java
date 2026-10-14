package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementOverrideTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        RemeasurementOverrideTenorDaysRangeRule rule = new RemeasurementOverrideTenorDaysRangeRule(80, 80);
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("x", "y");
        item.setTenorDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
