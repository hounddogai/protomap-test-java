package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseScheduleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PeriodCloseScheduleNameLengthRule rule = new PeriodCloseScheduleNameLengthRule(86400);
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
