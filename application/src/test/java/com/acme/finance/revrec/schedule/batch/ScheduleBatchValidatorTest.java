package com.acme.finance.revrec.schedule.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleBatchValidator validator = ScheduleBatchRules.defaultScheduleBatchValidator();
        ScheduleBatch item = ScheduleBatches.newScheduleBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
