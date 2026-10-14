package com.acme.finance.cashmgmt.sweep.sweeppolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepTierBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PrimarySweepTierBudgetRangeRule rule = new PrimarySweepTierBudgetRangeRule(8.2, 1928.2);
        PrimarySweepTier item = PrimarySweepTiers.newPrimarySweepTier("x", "y");
        item.setBudget(1929.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
