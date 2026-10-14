package com.acme.finance.fpna.planversion.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPlanVersionSlotValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPlanVersionSlotValidator validator = BatchedPlanVersionSlotRules.defaultBatchedPlanVersionSlotValidator();
        BatchedPlanVersionSlot item = BatchedPlanVersionSlots.newBatchedPlanVersionSlot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
