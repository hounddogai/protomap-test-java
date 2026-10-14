package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        StrictLimitBreachEstimateUpdatedAtRangeRule rule = new StrictLimitBreachEstimateUpdatedAtRangeRule(32, 1000);
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("x", "y");
        item.setUpdatedAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
