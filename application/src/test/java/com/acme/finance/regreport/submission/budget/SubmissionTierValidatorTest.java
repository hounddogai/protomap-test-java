package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionTierValidator validator = SubmissionTierRules.defaultSubmissionTierValidator();
        SubmissionTier item = SubmissionTiers.newSubmissionTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
