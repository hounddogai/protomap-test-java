package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionForecastCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SubmissionForecastCodeLengthRule rule = new SubmissionForecastCodeLengthRule(86400);
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
