package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLimitBreachEstimateTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictLimitBreachEstimateTitleLengthRule rule = new StrictLimitBreachEstimateTitleLengthRule(16);
        StrictLimitBreachEstimate item = StrictLimitBreachEstimates.newStrictLimitBreachEstimate("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
