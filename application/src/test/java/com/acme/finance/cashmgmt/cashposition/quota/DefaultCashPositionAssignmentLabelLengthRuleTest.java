package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCashPositionAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        DefaultCashPositionAssignmentLabelLengthRule rule = new DefaultCashPositionAssignmentLabelLengthRule(1000);
        DefaultCashPositionAssignment item = DefaultCashPositionAssignments.newDefaultCashPositionAssignment("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
