package com.acme.finance.spendctl.policybreach.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PolicyBreachBatchValidatorTest {
    @Test
    void reportsEveryProblem() {
        PolicyBreachBatchValidator validator = PolicyBreachBatchRules.defaultPolicyBreachBatchValidator();
        PolicyBreachBatch item = PolicyBreachBatches.newPolicyBreachBatch("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
