package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        EliminationAssignmentCodeLengthRule rule = new EliminationAssignmentCodeLengthRule(3600);
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
