package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleAssignmentRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ScheduleAssignmentRequiredLabelRule rule = new ScheduleAssignmentRequiredLabelRule("schedule assignment needs a value");
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
