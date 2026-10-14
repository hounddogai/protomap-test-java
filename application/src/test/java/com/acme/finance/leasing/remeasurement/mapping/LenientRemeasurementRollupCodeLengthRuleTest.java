package com.acme.finance.leasing.remeasurement.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementRollupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientRemeasurementRollupCodeLengthRule rule = new LenientRemeasurementRollupCodeLengthRule(255);
        LenientRemeasurementRollup item = LenientRemeasurementRollups.newLenientRemeasurementRollup("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
