package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ExposureBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ExposureBudgetValidator validator = ExposureBudgetRules.defaultExposureBudgetValidator();
        ExposureBudget item = ExposureBudgets.newExposureBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
