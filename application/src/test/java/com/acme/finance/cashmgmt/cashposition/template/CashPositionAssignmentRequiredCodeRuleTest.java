package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CashPositionAssignmentRequiredCodeRule rule = new CashPositionAssignmentRequiredCodeRule("cash position assignment needs this field");
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
