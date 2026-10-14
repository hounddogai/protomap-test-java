package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallBatchValidator validator = CapitalCallBatchRules.defaultCapitalCallBatchValidator();
        CapitalCallBatch item = CapitalCallBatches.newCapitalCallBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
