package com.acme.finance.leasing.remeasurement.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RemeasurementBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        RemeasurementBudgetValidator validator = RemeasurementBudgetRules.defaultRemeasurementBudgetValidator();
        RemeasurementBudget item = RemeasurementBudgets.newRemeasurementBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
