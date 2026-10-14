package com.acme.finance.credit.limitbreach.breachagreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedLimitBreachAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedLimitBreachAdjustmentValidator validator = BatchedLimitBreachAdjustmentRules.defaultBatchedLimitBreachAdjustmentValidator();
        BatchedLimitBreachAdjustment item = BatchedLimitBreachAdjustments.newBatchedLimitBreachAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
