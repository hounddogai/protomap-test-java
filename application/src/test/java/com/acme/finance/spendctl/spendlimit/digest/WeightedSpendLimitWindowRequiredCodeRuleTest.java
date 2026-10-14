package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedSpendLimitWindowRequiredCodeRule rule = new WeightedSpendLimitWindowRequiredCodeRule("weighted spend limit window needs a value");
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
