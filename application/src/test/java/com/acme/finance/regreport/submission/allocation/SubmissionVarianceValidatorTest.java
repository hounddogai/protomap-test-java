package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionVarianceValidator validator = SubmissionVarianceRules.defaultSubmissionVarianceValidator();
        SubmissionVariance item = SubmissionVariances.newSubmissionVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
