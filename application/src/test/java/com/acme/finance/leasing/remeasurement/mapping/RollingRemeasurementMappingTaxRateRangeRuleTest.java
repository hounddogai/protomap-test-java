package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        RollingRemeasurementMappingTaxRateRangeRule rule = new RollingRemeasurementMappingTaxRateRangeRule(5.7, 2461.6);
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("x", "y");
        item.setTaxRate(2463.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
