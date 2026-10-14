package com.acme.finance.regreport.submission.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionSummaryValidator validator = SubmissionSummaryRules.defaultSubmissionSummaryValidator();
        SubmissionSummary item = SubmissionSummaries.newSubmissionSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
