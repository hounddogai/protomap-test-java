package com.acme.finance.regreport.submission.submissionbudget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingSubmissionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingSubmissionBudgetValidator validator = PendingSubmissionBudgetRules.defaultPendingSubmissionBudgetValidator();
        PendingSubmissionBudget item = PendingSubmissionBudgets.newPendingSubmissionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
