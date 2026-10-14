package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDistributionBudgetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredDistributionBudgetRequiredCodeRule rule = new TieredDistributionBudgetRequiredCodeRule("tiered distribution budget needs this field");
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
