package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredRightOfUseBudgetTitleLengthRule rule = new TieredRightOfUseBudgetTitleLengthRule(1000);
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
