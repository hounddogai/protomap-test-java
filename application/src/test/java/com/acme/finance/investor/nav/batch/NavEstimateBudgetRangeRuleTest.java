package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NavEstimateBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        NavEstimateBudgetRangeRule rule = new NavEstimateBudgetRangeRule(3.0, 4441.8);
        NavEstimate item = NavEstimates.newNavEstimate("x", "y");
        item.setBudget(4443.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
