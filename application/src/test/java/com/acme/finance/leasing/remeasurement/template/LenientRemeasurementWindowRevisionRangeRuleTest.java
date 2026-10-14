package com.acme.finance.leasing.remeasurement.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientRemeasurementWindowRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        LenientRemeasurementWindowRevisionRangeRule rule = new LenientRemeasurementWindowRevisionRangeRule(1000, 3600);
        LenientRemeasurementWindow item = LenientRemeasurementWindows.newLenientRemeasurementWindow("x", "y");
        item.setRevision(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
