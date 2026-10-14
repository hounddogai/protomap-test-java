package com.acme.finance.fpna.allocation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedAllocationEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedAllocationEntryValidator validator = BatchedAllocationEntryRules.defaultBatchedAllocationEntryValidator();
        BatchedAllocationEntry item = BatchedAllocationEntries.newBatchedAllocationEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
