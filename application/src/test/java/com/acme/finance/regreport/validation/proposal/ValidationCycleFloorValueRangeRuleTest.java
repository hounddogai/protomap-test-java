package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationCycleFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        ValidationCycleFloorValueRangeRule rule = new ValidationCycleFloorValueRangeRule(1.1, 3205.2);
        ValidationCycle item = ValidationCycles.newValidationCycle("x", "y");
        item.setFloorValue(3206.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
