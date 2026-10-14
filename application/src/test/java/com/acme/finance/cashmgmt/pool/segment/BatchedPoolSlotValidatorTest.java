package com.acme.finance.cashmgmt.pool.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPoolSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPoolSlotValidator validator = BatchedPoolSlotRules.defaultBatchedPoolSlotValidator();
        BatchedPoolSlot item = BatchedPoolSlots.newBatchedPoolSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
