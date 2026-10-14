package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionAssignmentTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        CashPositionAssignmentTenorDaysRangeRule rule = new CashPositionAssignmentTenorDaysRangeRule(1000, 86400);
        CashPositionAssignment item = CashPositionAssignments.newCashPositionAssignment("x", "y");
        item.setTenorDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
