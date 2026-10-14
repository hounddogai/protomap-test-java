package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingVarianceBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        FilingVarianceBudgetRangeRule rule = new FilingVarianceBudgetRangeRule(6.5, 4950.6);
        FilingVariance item = FilingVariances.newFilingVariance("x", "y");
        item.setBudget(4952.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
