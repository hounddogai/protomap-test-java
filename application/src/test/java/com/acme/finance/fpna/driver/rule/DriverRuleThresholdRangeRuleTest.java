package com.acme.finance.fpna.driver.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverRuleThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        DriverRuleThresholdRangeRule rule = new DriverRuleThresholdRangeRule(8.4, 2244.8);
        DriverRule item = DriverRules.newDriverRule("x", "y");
        item.setThreshold(2246.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
