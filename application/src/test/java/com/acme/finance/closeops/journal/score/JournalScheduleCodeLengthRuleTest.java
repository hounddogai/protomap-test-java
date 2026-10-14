package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalScheduleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        JournalScheduleCodeLengthRule rule = new JournalScheduleCodeLengthRule(1000);
        JournalSchedule item = JournalSchedules.newJournalSchedule("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
