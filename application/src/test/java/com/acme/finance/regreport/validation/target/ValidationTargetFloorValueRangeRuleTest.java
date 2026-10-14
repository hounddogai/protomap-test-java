package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationTargetFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        ValidationTargetFloorValueRangeRule rule = new ValidationTargetFloorValueRangeRule(4.3, 2230.6);
        ValidationTarget item = ValidationTargets.newValidationTarget("x", "y");
        item.setFloorValue(2232.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
