package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCreditLineTargetCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        WeightedCreditLineTargetCapacityRangeRule rule = new WeightedCreditLineTargetCapacityRangeRule(80, 86400);
        WeightedCreditLineTarget item = WeightedCreditLineTargets.newWeightedCreditLineTarget("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
