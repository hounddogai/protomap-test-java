package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseMilestoneNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        GlobalRightOfUseMilestoneNotesLengthRule rule = new GlobalRightOfUseMilestoneNotesLengthRule(255);
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("x", "y");
        item.setNotes("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
