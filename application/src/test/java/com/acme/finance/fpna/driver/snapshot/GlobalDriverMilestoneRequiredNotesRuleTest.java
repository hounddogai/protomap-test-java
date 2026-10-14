package com.acme.finance.fpna.driver.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverMilestoneRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        GlobalDriverMilestoneRequiredNotesRule rule = new GlobalDriverMilestoneRequiredNotesRule("global driver milestone needs a value");
        GlobalDriverMilestone item = GlobalDriverMilestones.newGlobalDriverMilestone("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
