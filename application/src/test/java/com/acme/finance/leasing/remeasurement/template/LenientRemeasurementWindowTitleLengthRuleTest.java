package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LenientRemeasurementWindowTitleLengthRule rule = new LenientRemeasurementWindowTitleLengthRule(80);
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
