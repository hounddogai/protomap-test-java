package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualSpendLimitPreferenceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ManualSpendLimitPreferenceTitleLengthRule rule = new ManualSpendLimitPreferenceTitleLengthRule(86400);
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("x", "y");
        item.setTitle("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
