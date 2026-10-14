package com.acme.finance.leasing.rightofuse.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalRightOfUseBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalRightOfUseBudgetRequiredTitleRule rule = new RegionalRightOfUseBudgetRequiredTitleRule("regional right of use budget needs a value");
        RegionalRightOfUseBudget item = RegionalRightOfUseBudgets.newRegionalRightOfUseBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
