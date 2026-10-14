package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualSpendLimitPreferenceExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        ManualSpendLimitPreferenceExpiresAtRangeRule rule = new ManualSpendLimitPreferenceExpiresAtRangeRule(32, 120);
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("x", "y");
        item.setExpiresAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
