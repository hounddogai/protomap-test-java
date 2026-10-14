package com.acme.finance.leasing.lease.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseBudgetRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LeaseBudgetRequiredTitleRule rule = new LeaseBudgetRequiredTitleRule("lease budget needs an entry");
        LeaseBudget item = LeaseBudgets.newLeaseBudget("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
