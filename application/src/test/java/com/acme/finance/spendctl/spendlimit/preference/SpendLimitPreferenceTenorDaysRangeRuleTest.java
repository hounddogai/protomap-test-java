package com.acme.finance.spendctl.spendlimit.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitPreferenceTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        SpendLimitPreferenceTenorDaysRangeRule rule = new SpendLimitPreferenceTenorDaysRangeRule(16, 1000);
        SpendLimitPreference item = SpendLimitPreferences.newSpendLimitPreference("x", "y");
        item.setTenorDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
