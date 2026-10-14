package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        LegacySpendLimitWindowUpdatedAtRangeRule rule = new LegacySpendLimitWindowUpdatedAtRangeRule(32, 3600);
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("x", "y");
        item.setUpdatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
