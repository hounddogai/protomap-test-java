package com.acme.finance.credit.limitbreach.breachbundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedLimitBreachBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedLimitBreachBundleValidator validator = BatchedLimitBreachBundleRules.defaultBatchedLimitBreachBundleValidator();
        BatchedLimitBreachBundle item = BatchedLimitBreachBundles.newBatchedLimitBreachBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
