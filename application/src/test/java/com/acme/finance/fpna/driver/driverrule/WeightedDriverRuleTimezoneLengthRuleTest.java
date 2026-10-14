package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedDriverRuleTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        WeightedDriverRuleTimezoneLengthRule rule = new WeightedDriverRuleTimezoneLengthRule(64);
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("x", "y");
        item.setTimezone("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
