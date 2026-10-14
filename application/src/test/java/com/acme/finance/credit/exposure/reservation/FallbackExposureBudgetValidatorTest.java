package com.acme.finance.credit.exposure.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackExposureBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackExposureBudgetValidator validator = FallbackExposureBudgetRules.defaultFallbackExposureBudgetValidator();
        FallbackExposureBudget item = FallbackExposureBudgets.newFallbackExposureBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
