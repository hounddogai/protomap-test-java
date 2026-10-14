package com.acme.finance.revrec.schedule.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AdaptiveScheduleAssignmentRequiredTitleRule rule = new AdaptiveScheduleAssignmentRequiredTitleRule("adaptive schedule assignment needs a value");
        AdaptiveScheduleAssignment item = AdaptiveScheduleAssignments.newAdaptiveScheduleAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
