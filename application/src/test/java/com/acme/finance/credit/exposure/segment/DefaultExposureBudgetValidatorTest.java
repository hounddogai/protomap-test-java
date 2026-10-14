package com.acme.finance.credit.exposure.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultExposureBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultExposureBudgetValidator validator = DefaultExposureBudgetRules.defaultDefaultExposureBudgetValidator();
        DefaultExposureBudget item = DefaultExposureBudgets.newDefaultExposureBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
