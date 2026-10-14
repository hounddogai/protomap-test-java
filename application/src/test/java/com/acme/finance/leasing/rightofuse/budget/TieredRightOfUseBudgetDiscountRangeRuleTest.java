package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        TieredRightOfUseBudgetDiscountRangeRule rule = new TieredRightOfUseBudgetDiscountRangeRule(9.6, 2067.8);
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("x", "y");
        item.setDiscount(2069.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
