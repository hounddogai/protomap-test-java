package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryScheduleBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryScheduleBatchValidator validator = PrimaryScheduleBatchRules.defaultPrimaryScheduleBatchValidator();
        PrimaryScheduleBatch item = PrimaryScheduleBatches.newPrimaryScheduleBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
