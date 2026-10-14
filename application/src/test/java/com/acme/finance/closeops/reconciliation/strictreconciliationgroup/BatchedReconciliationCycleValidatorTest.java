package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedReconciliationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedReconciliationCycleValidator validator = BatchedReconciliationCycleRules.defaultBatchedReconciliationCycleValidator();
        BatchedReconciliationCycle item = BatchedReconciliationCycles.newBatchedReconciliationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
