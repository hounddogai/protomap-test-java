package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAssignmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        CapitalCallAssignmentValueDateRangeRule rule = new CapitalCallAssignmentValueDateRangeRule(32, 86400);
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("x", "y");
        item.setValueDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
