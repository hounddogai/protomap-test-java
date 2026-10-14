package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RollingRemeasurementMappingRequiredCodeRule rule = new RollingRemeasurementMappingRequiredCodeRule("rolling remeasurement mapping needs an entry");
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
