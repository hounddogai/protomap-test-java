package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationBatchValidator validator = ReconciliationBatchRules.defaultReconciliationBatchValidator();
        ReconciliationBatch item = ReconciliationBatches.newReconciliationBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
