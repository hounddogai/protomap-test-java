package com.acme.finance.closeops.accrual.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyAccrualPreferenceAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        LegacyAccrualPreferenceAttemptsRangeRule rule = new LegacyAccrualPreferenceAttemptsRangeRule(80, 3600);
        LegacyAccrualPreference item = LegacyAccrualPreferences.newLegacyAccrualPreference("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
