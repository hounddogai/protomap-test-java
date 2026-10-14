package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionScheduleMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        SubmissionScheduleMaximumRangeRule rule = new SubmissionScheduleMaximumRangeRule(1.4, 1117.2);
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("x", "y");
        item.setMaximum(1118.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
