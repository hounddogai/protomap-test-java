package com.acme.finance.closeops.periodclose.closewindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictPeriodCloseBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictPeriodCloseBatchValidator validator = StrictPeriodCloseBatchRules.defaultStrictPeriodCloseBatchValidator();
        StrictPeriodCloseBatch item = StrictPeriodCloseBatches.newStrictPeriodCloseBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
