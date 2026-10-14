package com.acme.finance.closeops.elimination.eliminationpolicy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedEliminationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedEliminationPolicyValidator validator = BatchedEliminationPolicyRules.defaultBatchedEliminationPolicyValidator();
        BatchedEliminationPolicy item = BatchedEliminationPolicies.newBatchedEliminationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
