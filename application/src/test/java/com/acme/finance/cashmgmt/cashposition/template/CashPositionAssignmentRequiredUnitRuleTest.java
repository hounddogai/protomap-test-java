package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CashPositionAssignmentRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        CashPositionAssignmentRequiredUnitRule rule = new CashPositionAssignmentRequiredUnitRule("cash position assignment needs an entry");
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
