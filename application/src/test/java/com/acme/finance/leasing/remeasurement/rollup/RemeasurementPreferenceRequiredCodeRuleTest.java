package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RemeasurementPreferenceRequiredCodeRule rule = new RemeasurementPreferenceRequiredCodeRule("remeasurement preference needs an entry");
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
