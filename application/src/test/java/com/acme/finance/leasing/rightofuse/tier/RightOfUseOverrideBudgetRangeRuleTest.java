package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseOverrideBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        RightOfUseOverrideBudgetRangeRule rule = new RightOfUseOverrideBudgetRangeRule(8.3, 4858.8);
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("x", "y");
        item.setBudget(4860.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
