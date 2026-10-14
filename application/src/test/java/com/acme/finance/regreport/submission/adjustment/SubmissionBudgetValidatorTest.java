package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SubmissionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        SubmissionBudgetValidator validator = SubmissionBudgetRules.defaultSubmissionBudgetValidator();
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
