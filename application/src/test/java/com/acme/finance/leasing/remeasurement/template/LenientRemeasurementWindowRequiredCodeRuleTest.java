package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientRemeasurementWindowRequiredCodeRule rule = new LenientRemeasurementWindowRequiredCodeRule("lenient remeasurement window needs an entry");
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
