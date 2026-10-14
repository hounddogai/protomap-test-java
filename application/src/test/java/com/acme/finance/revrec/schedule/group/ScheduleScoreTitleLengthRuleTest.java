package com.acme.finance.revrec.schedule.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduleScoreTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduleScoreTitleLengthRule rule = new ScheduleScoreTitleLengthRule(3600);
        ScheduleScore item = ScheduleScores.newScheduleScore("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
