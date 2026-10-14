package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        TieredRightOfUseBudgetRequiredTitleRule rule = new TieredRightOfUseBudgetRequiredTitleRule("tiered right of use budget needs this field");
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
