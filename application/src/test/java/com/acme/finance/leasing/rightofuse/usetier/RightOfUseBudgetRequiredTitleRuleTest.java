package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RightOfUseBudgetRequiredTitleRule rule = new RightOfUseBudgetRequiredTitleRule("right of use budget needs a value");
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
