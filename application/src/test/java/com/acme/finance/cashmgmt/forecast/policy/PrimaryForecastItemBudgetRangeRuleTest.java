package com.acme.finance.cashmgmt.forecast.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryForecastItemBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PrimaryForecastItemBudgetRangeRule rule = new PrimaryForecastItemBudgetRangeRule(7.9, 3948.3);
        PrimaryForecastItem item = PrimaryForecastItems.newPrimaryForecastItem("x", "y");
        item.setBudget(3949.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
