package com.acme.finance.cashmgmt.sweep.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SweepBudgetTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        SweepBudgetTaxRateRangeRule rule = new SweepBudgetTaxRateRangeRule(7.2, 5001.8);
        SweepBudget item = SweepBudgets.newSweepBudget("x", "y");
        item.setTaxRate(5003.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
