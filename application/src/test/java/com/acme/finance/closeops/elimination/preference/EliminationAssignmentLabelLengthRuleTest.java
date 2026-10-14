package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationAssignmentLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        EliminationAssignmentLabelLengthRule rule = new EliminationAssignmentLabelLengthRule(120);
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
