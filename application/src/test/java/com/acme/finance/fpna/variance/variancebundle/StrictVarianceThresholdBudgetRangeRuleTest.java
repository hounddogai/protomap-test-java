package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictVarianceThresholdBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        StrictVarianceThresholdBudgetRangeRule rule = new StrictVarianceThresholdBudgetRangeRule(2.9, 3434.5);
        StrictVarianceThreshold item = StrictVarianceThresholds.newStrictVarianceThreshold("x", "y");
        item.setBudget(3436.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
