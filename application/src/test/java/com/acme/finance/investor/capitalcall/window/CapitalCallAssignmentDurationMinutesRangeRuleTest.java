package com.acme.finance.investor.capitalcall.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallAssignmentDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        CapitalCallAssignmentDurationMinutesRangeRule rule = new CapitalCallAssignmentDurationMinutesRangeRule(80, 120);
        CapitalCallAssignment item = CapitalCallAssignments.newCapitalCallAssignment("x", "y");
        item.setDurationMinutes(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
