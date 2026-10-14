package com.acme.finance.fpna.headcountplan.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class HeadcountPlanBudgetTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        HeadcountPlanBudgetTaxRateRangeRule rule = new HeadcountPlanBudgetTaxRateRangeRule(3.8, 2779.0);
        HeadcountPlanBudget item = HeadcountPlanBudgets.newHeadcountPlanBudget("x", "y");
        item.setTaxRate(2780.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
