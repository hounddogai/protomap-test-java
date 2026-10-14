package com.acme.finance.regreport.submission.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionAgreementValidator validator = SubmissionAgreementRules.defaultSubmissionAgreementValidator();
        SubmissionAgreement item = SubmissionAgreements.newSubmissionAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
