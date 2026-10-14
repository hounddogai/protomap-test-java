package com.acme.finance.closeops.periodclose.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseMappingBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PeriodCloseMappingBudgetRangeRule rule = new PeriodCloseMappingBudgetRangeRule(0.1, 4223.8);
        PeriodCloseMapping item = PeriodCloseMappings.newPeriodCloseMapping("x", "y");
        item.setBudget(4225.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
