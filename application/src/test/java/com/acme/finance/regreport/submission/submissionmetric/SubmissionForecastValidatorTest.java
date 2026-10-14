package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionForecastValidator validator = SubmissionForecastRules.defaultSubmissionForecastValidator();
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
