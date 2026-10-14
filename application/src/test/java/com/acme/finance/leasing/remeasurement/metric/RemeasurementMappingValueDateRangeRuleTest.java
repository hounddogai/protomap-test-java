package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementMappingValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        RemeasurementMappingValueDateRangeRule rule = new RemeasurementMappingValueDateRangeRule(255, 86400);
        RemeasurementMapping item = RemeasurementMappings.newRemeasurementMapping("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
