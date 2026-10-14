package com.acme.finance.revrec.schedule.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduleAssignmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        ScheduleAssignmentValueDateRangeRule rule = new ScheduleAssignmentValueDateRangeRule(32, 80);
        ScheduleAssignment item = ScheduleAssignments.newScheduleAssignment("x", "y");
        item.setValueDate(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
