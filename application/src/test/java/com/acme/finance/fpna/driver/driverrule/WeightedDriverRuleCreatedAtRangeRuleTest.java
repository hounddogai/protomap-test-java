package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedDriverRuleCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        WeightedDriverRuleCreatedAtRangeRule rule = new WeightedDriverRuleCreatedAtRangeRule(16, 32);
        WeightedDriverRule item = WeightedDriverRules.newWeightedDriverRule("x", "y");
        item.setCreatedAt(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
