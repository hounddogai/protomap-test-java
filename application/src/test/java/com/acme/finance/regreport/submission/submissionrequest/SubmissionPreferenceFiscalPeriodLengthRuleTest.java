package com.acme.finance.regreport.submission.submissionrequest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionPreferenceFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        SubmissionPreferenceFiscalPeriodLengthRule rule = new SubmissionPreferenceFiscalPeriodLengthRule(64);
        SubmissionPreference item = SubmissionPreferences.newSubmissionPreference("x", "y");
        item.setFiscalPeriod("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
