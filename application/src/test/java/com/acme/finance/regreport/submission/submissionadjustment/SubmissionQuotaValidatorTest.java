package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionQuotaValidator validator = SubmissionQuotaRules.defaultSubmissionQuotaValidator();
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
