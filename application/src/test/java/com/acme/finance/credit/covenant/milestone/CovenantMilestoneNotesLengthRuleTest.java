package com.acme.finance.credit.covenant.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CovenantMilestoneNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        CovenantMilestoneNotesLengthRule rule = new CovenantMilestoneNotesLengthRule(86400);
        CovenantMilestone item = CovenantMilestones.newCovenantMilestone("x", "y");
        item.setNotes("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
