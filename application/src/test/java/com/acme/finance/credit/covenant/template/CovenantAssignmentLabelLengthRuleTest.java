package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CovenantAssignmentLabelLengthRule rule = new CovenantAssignmentLabelLengthRule(64);
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
