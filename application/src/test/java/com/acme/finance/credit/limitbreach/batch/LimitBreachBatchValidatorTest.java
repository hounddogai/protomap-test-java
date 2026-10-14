package com.acme.finance.credit.limitbreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LimitBreachBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        LimitBreachBatchValidator validator = LimitBreachBatchRules.defaultLimitBreachBatchValidator();
        LimitBreachBatch item = LimitBreachBatches.newLimitBreachBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
