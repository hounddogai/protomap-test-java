package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LimitBreachAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        LimitBreachAssignmentFloorValueRangeRule rule = new LimitBreachAssignmentFloorValueRangeRule(0.6, 3945.5);
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("x", "y");
        item.setFloorValue(3947.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
