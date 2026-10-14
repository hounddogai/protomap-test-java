package com.acme.finance.revrec.schedule.schedulenotice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultScheduleMilestoneNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        DefaultScheduleMilestoneNotesLengthRule rule = new DefaultScheduleMilestoneNotesLengthRule(80);
        DefaultScheduleMilestone item = DefaultScheduleMilestones.newDefaultScheduleMilestone("x", "y");
        item.setNotes("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
