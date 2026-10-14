package com.acme.finance.leasing.remeasurement.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementOverrideTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RemeasurementOverrideTitleLengthRule rule = new RemeasurementOverrideTitleLengthRule(64);
        RemeasurementOverride item = RemeasurementOverrides.newRemeasurementOverride("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
