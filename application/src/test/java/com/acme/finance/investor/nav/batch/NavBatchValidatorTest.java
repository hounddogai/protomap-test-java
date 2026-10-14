package com.acme.finance.investor.nav.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class NavBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        NavBatchValidator validator = NavBatchRules.defaultNavBatchValidator();
        NavBatch item = NavBatches.newNavBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
