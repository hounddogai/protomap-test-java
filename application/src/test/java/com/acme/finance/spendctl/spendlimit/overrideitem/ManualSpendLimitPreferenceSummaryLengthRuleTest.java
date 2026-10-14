package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualSpendLimitPreferenceSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        ManualSpendLimitPreferenceSummaryLengthRule rule = new ManualSpendLimitPreferenceSummaryLengthRule(32);
        ManualSpendLimitPreference item = ManualSpendLimitPreferences.newManualSpendLimitPreference("x", "y");
        item.setSummary("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
