package com.acme.finance.investor.distribution.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredDistributionBudgetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredDistributionBudgetRequiredNameRule rule = new TieredDistributionBudgetRequiredNameRule("tiered distribution budget needs a value");
        TieredDistributionBudget item = TieredDistributionBudgets.newTieredDistributionBudget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
