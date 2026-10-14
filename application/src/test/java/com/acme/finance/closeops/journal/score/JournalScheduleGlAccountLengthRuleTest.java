package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalScheduleGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        JournalScheduleGlAccountLengthRule rule = new JournalScheduleGlAccountLengthRule(80);
        JournalSchedule item = JournalSchedules.newJournalSchedule("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
