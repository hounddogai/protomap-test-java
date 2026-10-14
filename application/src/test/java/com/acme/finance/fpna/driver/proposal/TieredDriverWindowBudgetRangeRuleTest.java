package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredDriverWindowBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        TieredDriverWindowBudgetRangeRule rule = new TieredDriverWindowBudgetRangeRule(9.7, 4267.6);
        TieredDriverWindow item = TieredDriverWindows.newTieredDriverWindow("x", "y");
        item.setBudget(4269.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
