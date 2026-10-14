package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSpendLimitPreferenceRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        RollingSpendLimitPreferenceRatioRangeRule rule = new RollingSpendLimitPreferenceRatioRangeRule(3.8, 4157.8);
        RollingSpendLimitPreference item = RollingSpendLimitPreferences.newRollingSpendLimitPreference("x", "y");
        item.setRatio(4159.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
