package com.acme.finance.taxops.provision.provisionsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultProvisionPreferenceDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        DefaultProvisionPreferenceDurationMinutesRangeRule rule = new DefaultProvisionPreferenceDurationMinutesRangeRule(80, 80);
        DefaultProvisionPreference item = DefaultProvisionPreferences.newDefaultProvisionPreference("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
