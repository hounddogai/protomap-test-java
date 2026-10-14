package com.acme.finance.leasing.rightofuse.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalRightOfUseMilestoneRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        GlobalRightOfUseMilestoneRequiredNotesRule rule = new GlobalRightOfUseMilestoneRequiredNotesRule("global right of use milestone needs an entry");
        GlobalRightOfUseMilestone item = GlobalRightOfUseMilestones.newGlobalRightOfUseMilestone("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
