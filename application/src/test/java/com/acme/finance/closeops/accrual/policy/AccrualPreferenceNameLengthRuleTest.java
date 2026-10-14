package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualPreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AccrualPreferenceNameLengthRule rule = new AccrualPreferenceNameLengthRule(80);
        AccrualPreference item = AccrualPreferences.newAccrualPreference("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
