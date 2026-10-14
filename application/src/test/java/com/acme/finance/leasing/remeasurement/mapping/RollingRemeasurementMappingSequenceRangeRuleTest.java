package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingRemeasurementMappingSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        RollingRemeasurementMappingSequenceRangeRule rule = new RollingRemeasurementMappingSequenceRangeRule(32, 86400);
        RollingRemeasurementMapping item = RollingRemeasurementMappings.newRollingRemeasurementMapping("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
