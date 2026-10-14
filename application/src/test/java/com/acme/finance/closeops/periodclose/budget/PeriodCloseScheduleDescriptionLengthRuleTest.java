package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseScheduleDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        PeriodCloseScheduleDescriptionLengthRule rule = new PeriodCloseScheduleDescriptionLengthRule(86400);
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("x", "y");
        item.setDescription("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
