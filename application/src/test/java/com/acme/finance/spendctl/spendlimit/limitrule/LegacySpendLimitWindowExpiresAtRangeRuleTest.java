package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowExpiresAtRangeRuleTest {
    @Test
    void flagsValuesAboveExpiresAt() {
        LegacySpendLimitWindowExpiresAtRangeRule rule = new LegacySpendLimitWindowExpiresAtRangeRule(86400, 86400);
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("x", "y");
        item.setExpiresAt(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
