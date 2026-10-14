package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallAssignmentNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CapitalCallAssignmentNameLengthRule rule = new CapitalCallAssignmentNameLengthRule(1000);
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
