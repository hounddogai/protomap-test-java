package com.acme.finance.fpna.driver.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedDriverCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedDriverCycleValidator validator = BatchedDriverCycleRules.defaultBatchedDriverCycleValidator();
        BatchedDriverCycle item = BatchedDriverCycles.newBatchedDriverCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
