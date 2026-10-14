package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        JournalScheduleRequiredCodeRule rule = new JournalScheduleRequiredCodeRule("journal schedule needs an entry");
        JournalSchedule item = JournalSchedules.newJournalSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
