package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualPreferenceAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        AccrualPreferenceAttemptsRangeRule rule = new AccrualPreferenceAttemptsRangeRule(32, 1000);
        AccrualPreference item = AccrualPreferences.newAccrualPreference("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
