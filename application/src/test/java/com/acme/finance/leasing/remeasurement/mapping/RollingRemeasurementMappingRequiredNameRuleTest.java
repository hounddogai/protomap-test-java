package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RollingRemeasurementMappingRequiredNameRule rule = new RollingRemeasurementMappingRequiredNameRule("rolling remeasurement mapping needs a value");
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
