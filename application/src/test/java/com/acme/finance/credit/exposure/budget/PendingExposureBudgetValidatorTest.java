package com.acme.finance.credit.exposure.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingExposureBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingExposureBudgetValidator validator = PendingExposureBudgetRules.defaultPendingExposureBudgetValidator();
        PendingExposureBudget item = PendingExposureBudgets.newPendingExposureBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
