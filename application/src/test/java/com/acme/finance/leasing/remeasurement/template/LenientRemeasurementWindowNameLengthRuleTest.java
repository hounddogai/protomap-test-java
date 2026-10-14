package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LenientRemeasurementWindowNameLengthRule rule = new LenientRemeasurementWindowNameLengthRule(120);
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
