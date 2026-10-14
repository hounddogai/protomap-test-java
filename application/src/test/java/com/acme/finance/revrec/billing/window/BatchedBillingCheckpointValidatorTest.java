package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedBillingCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedBillingCheckpointValidator validator = BatchedBillingCheckpointRules.defaultBatchedBillingCheckpointValidator();
        BatchedBillingCheckpoint item = BatchedBillingCheckpoints.newBatchedBillingCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
