package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        StrictLimitBreachEstimateGraceDaysRangeRule rule = new StrictLimitBreachEstimateGraceDaysRangeRule(32, 64);
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("x", "y");
        item.setGraceDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
