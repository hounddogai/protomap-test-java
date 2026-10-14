package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionPreferenceTimezoneLengthRuleTest {
    @Test
    void flagsALongTimezone() {
        SubmissionPreferenceTimezoneLengthRule rule = new SubmissionPreferenceTimezoneLengthRule(1000);
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("x", "y");
        item.setTimezone("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTimezone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
