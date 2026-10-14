package com.acme.finance.fpna.variance.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceGroupBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        VarianceGroupBudgetRangeRule rule = new VarianceGroupBudgetRangeRule(8.4, 1395.6);
        VarianceGroup item = VarianceGroups.newVarianceGroup("x", "y");
        item.setBudget(1397.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
