package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionForecastRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SubmissionForecastRequiredCodeRule rule = new SubmissionForecastRequiredCodeRule("submission forecast needs an entry");
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
