package com.acme.finance.investor.fund.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundPlanQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        FundPlanQuantityRangeRule rule = new FundPlanQuantityRangeRule(255, 3600);
        FundPlan item = FundPlans.newFundPlan("x", "y");
        item.setQuantity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
