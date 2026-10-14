package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CashPositionAssignmentRequiredLabelRule rule = new CashPositionAssignmentRequiredLabelRule("cash position assignment needs a value");
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
