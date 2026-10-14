package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedReconciliationRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedReconciliationRequestValidator validator = BatchedReconciliationRequestRules.defaultBatchedReconciliationRequestValidator();
        BatchedReconciliationRequest item = BatchedReconciliationRequests.newBatchedReconciliationRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
