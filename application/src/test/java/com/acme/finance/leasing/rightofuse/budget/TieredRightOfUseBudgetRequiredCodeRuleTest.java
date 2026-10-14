package com.acme.finance.leasing.rightofuse.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredRightOfUseBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredRightOfUseBudgetRequiredCodeRule rule = new TieredRightOfUseBudgetRequiredCodeRule("tiered right of use budget needs a value");
        TieredRightOfUseBudget item = TieredRightOfUseBudgets.newTieredRightOfUseBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
