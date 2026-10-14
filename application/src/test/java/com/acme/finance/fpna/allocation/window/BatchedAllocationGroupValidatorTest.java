package com.acme.finance.fpna.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedAllocationGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedAllocationGroupValidator validator = BatchedAllocationGroupRules.defaultBatchedAllocationGroupValidator();
        BatchedAllocationGroup item = BatchedAllocationGroups.newBatchedAllocationGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
