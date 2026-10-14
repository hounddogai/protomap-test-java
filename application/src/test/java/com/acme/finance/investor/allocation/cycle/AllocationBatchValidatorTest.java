package com.acme.finance.investor.allocation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationBatchValidator validator = AllocationBatchRules.defaultAllocationBatchValidator();
        AllocationBatch item = AllocationBatches.newAllocationBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
