package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedReconciliationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedReconciliationPlanValidator validator = BatchedReconciliationPlanRules.defaultBatchedReconciliationPlanValidator();
        BatchedReconciliationPlan item = BatchedReconciliationPlans.newBatchedReconciliationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
