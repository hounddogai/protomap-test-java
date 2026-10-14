package com.acme.finance.closeops.journal.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalScheduleRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        JournalScheduleRequiredGlAccountRule rule = new JournalScheduleRequiredGlAccountRule("journal schedule needs this field");
        JournalSchedule item = JournalSchedules.newJournalSchedule("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
