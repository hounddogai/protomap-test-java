package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalExposureMappingCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        GlobalExposureMappingCapacityRangeRule rule = new GlobalExposureMappingCapacityRangeRule(32, 64);
        GlobalExposureMapping item = GlobalExposureMappings.newGlobalExposureMapping("x", "y");
        item.setCapacity(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
