package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualPreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AccrualPreferenceRequiredTitleRule rule = new AccrualPreferenceRequiredTitleRule("accrual preference needs a value");
        AccrualPreference item = AccrualPreferences.newAccrualPreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
