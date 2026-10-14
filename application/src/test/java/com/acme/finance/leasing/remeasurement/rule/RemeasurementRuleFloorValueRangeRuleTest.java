package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RemeasurementRuleFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RemeasurementRuleFloorValueRangeRule rule = new RemeasurementRuleFloorValueRangeRule(2.8, 1659.8);
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("x", "y");
        item.setFloorValue(1661.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
