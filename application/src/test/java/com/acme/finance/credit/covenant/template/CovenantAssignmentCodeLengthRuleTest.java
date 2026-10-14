package com.acme.finance.credit.covenant.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CovenantAssignmentCodeLengthRule rule = new CovenantAssignmentCodeLengthRule(120);
        CovenantAssignment item = CovenantAssignments.newCovenantAssignment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
