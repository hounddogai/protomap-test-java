package com.acme.finance.investor.fund.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FundPreferenceBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        FundPreferenceBudgetRangeRule rule = new FundPreferenceBudgetRangeRule(5.4, 4083.8);
        FundPreference item = FundPreferences.newFundPreference("x", "y");
        item.setBudget(4085.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
