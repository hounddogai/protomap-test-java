package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        EliminationAssignmentTitleLengthRule rule = new EliminationAssignmentTitleLengthRule(32);
        EliminationAssignment item = EliminationAssignments.newEliminationAssignment("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
