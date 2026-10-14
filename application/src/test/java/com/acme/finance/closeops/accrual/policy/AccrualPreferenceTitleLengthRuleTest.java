package com.acme.finance.closeops.accrual.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualPreferenceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AccrualPreferenceTitleLengthRule rule = new AccrualPreferenceTitleLengthRule(1000);
        AccrualPreference item = AccrualPreferences.newAccrualPreference("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
