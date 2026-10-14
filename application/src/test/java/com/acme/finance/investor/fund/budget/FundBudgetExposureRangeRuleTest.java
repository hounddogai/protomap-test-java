package com.acme.finance.investor.fund.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundBudgetExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        FundBudgetExposureRangeRule rule = new FundBudgetExposureRangeRule(9.9, 3035.1);
        FundBudget item = FundBudgets.newFundBudget("x", "y");
        item.setExposure(3036.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
