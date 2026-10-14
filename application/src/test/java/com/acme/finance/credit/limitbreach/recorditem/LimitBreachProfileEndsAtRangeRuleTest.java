package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachProfileEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        LimitBreachProfileEndsAtRangeRule rule = new LimitBreachProfileEndsAtRangeRule(255, 1000);
        LimitBreachProfile item = LimitBreachProfiles.newLimitBreachProfile("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
