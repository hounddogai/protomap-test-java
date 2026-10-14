package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackRightOfUseBudgetRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        FallbackRightOfUseBudgetRatioRangeRule rule = new FallbackRightOfUseBudgetRatioRangeRule(3.7, 4694.5);
        FallbackRightOfUseBudget item = FallbackRightOfUseBudgets.newFallbackRightOfUseBudget("x", "y");
        item.setRatio(4696.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
