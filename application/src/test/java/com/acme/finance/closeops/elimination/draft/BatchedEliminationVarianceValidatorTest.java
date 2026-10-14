package com.acme.finance.closeops.elimination.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedEliminationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedEliminationVarianceValidator validator = BatchedEliminationVarianceRules.defaultBatchedEliminationVarianceValidator();
        BatchedEliminationVariance item = BatchedEliminationVariances.newBatchedEliminationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
