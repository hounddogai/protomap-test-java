package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionScheduleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionScheduleRequiredCodeRule rule = new SubmissionScheduleRequiredCodeRule("submission schedule needs an entry");
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
