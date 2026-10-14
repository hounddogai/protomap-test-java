package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualScheduleNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        AccrualScheduleNotesLengthRule rule = new AccrualScheduleNotesLengthRule(64);
        AccrualSchedule item = AccrualSchedules.newAccrualSchedule("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
