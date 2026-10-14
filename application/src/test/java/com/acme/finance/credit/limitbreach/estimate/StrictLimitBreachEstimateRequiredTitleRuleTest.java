package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictLimitBreachEstimateRequiredTitleRule rule = new StrictLimitBreachEstimateRequiredTitleRule("strict limit breach estimate needs an entry");
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
