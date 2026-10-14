package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientRemeasurementWindowCodeLengthRule rule = new LenientRemeasurementWindowCodeLengthRule(255);
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
