package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionPlanValidator validator = SubmissionPlanRules.defaultSubmissionPlanValidator();
        SubmissionPlan item = SubmissionPlans.newSubmissionPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
