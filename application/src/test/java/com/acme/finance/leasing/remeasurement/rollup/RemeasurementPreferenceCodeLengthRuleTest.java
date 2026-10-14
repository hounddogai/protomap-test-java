package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RemeasurementPreferenceCodeLengthRule rule = new RemeasurementPreferenceCodeLengthRule(16);
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
