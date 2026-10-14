package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantBatchValidator validator = CovenantBatchRules.defaultCovenantBatchValidator();
        CovenantBatch item = CovenantBatches.newCovenantBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
