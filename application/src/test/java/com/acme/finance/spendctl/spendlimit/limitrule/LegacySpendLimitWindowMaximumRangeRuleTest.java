package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        LegacySpendLimitWindowMaximumRangeRule rule = new LegacySpendLimitWindowMaximumRangeRule(2.9, 100.2);
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("x", "y");
        item.setMaximum(101.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
