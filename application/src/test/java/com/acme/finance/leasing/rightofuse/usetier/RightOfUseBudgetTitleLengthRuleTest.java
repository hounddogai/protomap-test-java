package com.acme.finance.leasing.rightofuse.usetier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RightOfUseBudgetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RightOfUseBudgetTitleLengthRule rule = new RightOfUseBudgetTitleLengthRule(80);
        RightOfUseBudget item = RightOfUseBudgets.newRightOfUseBudget("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
