package com.acme.finance.closeops.accrual.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyAccrualPreferenceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        LegacyAccrualPreferenceRequiredLabelRule rule = new LegacyAccrualPreferenceRequiredLabelRule("legacy accrual preference needs a value");
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
