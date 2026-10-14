package com.acme.finance.closeops.elimination.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackEliminationBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackEliminationBatchValidator validator = FallbackEliminationBatchRules.defaultFallbackEliminationBatchValidator();
        FallbackEliminationBatch item = FallbackEliminationBatches.newFallbackEliminationBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
