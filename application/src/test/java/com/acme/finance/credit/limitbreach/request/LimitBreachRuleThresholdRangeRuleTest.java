package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachRuleThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        LimitBreachRuleThresholdRangeRule rule = new LimitBreachRuleThresholdRangeRule(10.0, 1902.9);
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("x", "y");
        item.setThreshold(1904.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
