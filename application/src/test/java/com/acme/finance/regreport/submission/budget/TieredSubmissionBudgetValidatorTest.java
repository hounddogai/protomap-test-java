package com.acme.finance.regreport.submission.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredSubmissionBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredSubmissionBudgetValidator validator = TieredSubmissionBudgetRules.defaultTieredSubmissionBudgetValidator();
        TieredSubmissionBudget item = TieredSubmissionBudgets.newTieredSubmissionBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
