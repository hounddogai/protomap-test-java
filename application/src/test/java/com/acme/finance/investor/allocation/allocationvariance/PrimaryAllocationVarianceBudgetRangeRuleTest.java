package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PrimaryAllocationVarianceBudgetRangeRule rule = new PrimaryAllocationVarianceBudgetRangeRule(8.3, 1887.4);
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("x", "y");
        item.setBudget(1888.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
