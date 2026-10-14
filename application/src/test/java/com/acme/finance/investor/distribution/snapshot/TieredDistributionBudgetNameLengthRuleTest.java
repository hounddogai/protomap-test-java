package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDistributionBudgetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        TieredDistributionBudgetNameLengthRule rule = new TieredDistributionBudgetNameLengthRule(3600);
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("x", "y");
        item.setName("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
