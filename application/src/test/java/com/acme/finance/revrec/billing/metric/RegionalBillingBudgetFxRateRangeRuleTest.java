package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalBillingBudgetFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        RegionalBillingBudgetFxRateRangeRule rule = new RegionalBillingBudgetFxRateRangeRule(7.2, 4236.8);
        RegionalBillingBudget item = RegionalBillingBudgets.newRegionalBillingBudget("x", "y");
        item.setFxRate(4238.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
