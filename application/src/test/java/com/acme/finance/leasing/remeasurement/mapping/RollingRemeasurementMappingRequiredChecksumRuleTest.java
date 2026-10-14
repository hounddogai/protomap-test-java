package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        RollingRemeasurementMappingRequiredChecksumRule rule = new RollingRemeasurementMappingRequiredChecksumRule("rolling remeasurement mapping needs an entry");
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
