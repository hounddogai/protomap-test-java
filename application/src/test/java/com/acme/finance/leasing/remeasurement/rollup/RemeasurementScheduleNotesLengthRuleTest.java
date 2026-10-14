package com.acme.finance.leasing.remeasurement.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RemeasurementScheduleNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        RemeasurementScheduleNotesLengthRule rule = new RemeasurementScheduleNotesLengthRule(64);
        RemeasurementSchedule item = RemeasurementSchedules.newRemeasurementSchedule("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
