package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientRemeasurementRollupRequiredCodeRule rule = new LenientRemeasurementRollupRequiredCodeRule("lenient remeasurement rollup needs this field");
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
