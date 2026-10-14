package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitEntryAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        SpendLimitEntryAttemptsRangeRule rule = new SpendLimitEntryAttemptsRangeRule(16, 16);
        SpendLimitEntry item = SpendLimitEntries.newSpendLimitEntry("x", "y");
        item.setAttempts(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
