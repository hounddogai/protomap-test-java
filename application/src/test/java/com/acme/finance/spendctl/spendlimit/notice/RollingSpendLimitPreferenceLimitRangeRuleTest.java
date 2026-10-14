package com.acme.finance.spendctl.spendlimit.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingSpendLimitPreferenceLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        RollingSpendLimitPreferenceLimitRangeRule rule = new RollingSpendLimitPreferenceLimitRangeRule(16, 16);
        RollingSpendLimitPreference item = RollingSpendLimitPreferences.newRollingSpendLimitPreference("x", "y");
        item.setLimit(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
