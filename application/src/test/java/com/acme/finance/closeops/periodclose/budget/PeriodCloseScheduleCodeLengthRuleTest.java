package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PeriodCloseScheduleCodeLengthRule rule = new PeriodCloseScheduleCodeLengthRule(80);
        PeriodCloseSchedule item = PeriodCloseSchedules.newPeriodCloseSchedule("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
