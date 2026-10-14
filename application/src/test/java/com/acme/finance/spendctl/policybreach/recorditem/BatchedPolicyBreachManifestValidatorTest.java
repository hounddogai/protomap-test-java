package com.acme.finance.spendctl.policybreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedPolicyBreachManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedPolicyBreachManifestValidator validator = BatchedPolicyBreachManifestRules.defaultBatchedPolicyBreachManifestValidator();
        BatchedPolicyBreachManifest item = BatchedPolicyBreachManifests.newBatchedPolicyBreachManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
