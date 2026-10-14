package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementPreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RemeasurementPreferenceRequiredTitleRule rule = new RemeasurementPreferenceRequiredTitleRule("remeasurement preference needs this field");
        RemeasurementPreference item = RemeasurementPreferences.newRemeasurementPreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
