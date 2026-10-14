package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LenientRemeasurementWindowRequiredNameRule rule = new LenientRemeasurementWindowRequiredNameRule("lenient remeasurement window needs an entry");
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
