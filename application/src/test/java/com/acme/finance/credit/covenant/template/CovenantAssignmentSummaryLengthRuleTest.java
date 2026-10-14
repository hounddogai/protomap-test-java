package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAssignmentSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        CovenantAssignmentSummaryLengthRule rule = new CovenantAssignmentSummaryLengthRule(86400);
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("x", "y");
        item.setSummary("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
