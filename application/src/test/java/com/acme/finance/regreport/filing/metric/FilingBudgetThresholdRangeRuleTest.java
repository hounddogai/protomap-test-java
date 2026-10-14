package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBudgetThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        FilingBudgetThresholdRangeRule rule = new FilingBudgetThresholdRangeRule(2.3, 4083.7);
        FilingBudget item = FilingBudgets.newFilingBudget("x", "y");
        item.setThreshold(4085.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
