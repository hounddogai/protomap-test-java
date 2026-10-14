package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionForecastRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        SubmissionForecastRequiredLocaleRule rule = new SubmissionForecastRequiredLocaleRule("submission forecast needs this field");
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
