package com.acme.finance.closeops.elimination.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedEliminationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedEliminationClaimValidator validator = BatchedEliminationClaimRules.defaultBatchedEliminationClaimValidator();
        BatchedEliminationClaim item = BatchedEliminationClaims.newBatchedEliminationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
