package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        TieredRightOfUseBudgetMarginRangeRule rule = new TieredRightOfUseBudgetMarginRangeRule(3.9, 212.9);
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("x", "y");
        item.setMargin(214.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
