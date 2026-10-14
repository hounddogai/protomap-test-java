package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedDriverRuleFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        WeightedDriverRuleFloorValueRangeRule rule = new WeightedDriverRuleFloorValueRangeRule(0.5, 1125.8);
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("x", "y");
        item.setFloorValue(1127.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
