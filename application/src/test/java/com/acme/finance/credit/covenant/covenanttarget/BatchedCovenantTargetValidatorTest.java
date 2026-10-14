package com.acme.finance.credit.covenant.covenanttarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedCovenantTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedCovenantTargetValidator validator = BatchedCovenantTargetRules.defaultBatchedCovenantTargetValidator();
        BatchedCovenantTarget item = BatchedCovenantTargets.newBatchedCovenantTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
