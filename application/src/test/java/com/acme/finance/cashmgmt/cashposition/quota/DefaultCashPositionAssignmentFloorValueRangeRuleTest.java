package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultCashPositionAssignmentFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        DefaultCashPositionAssignmentFloorValueRangeRule rule = new DefaultCashPositionAssignmentFloorValueRangeRule(5.6, 1202.0);
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("x", "y");
        item.setFloorValue(1203.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
