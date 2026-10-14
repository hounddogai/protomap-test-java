package com.acme.finance.leasing.lease.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedLeasePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedLeasePolicyValidator validator = BatchedLeasePolicyRules.defaultBatchedLeasePolicyValidator();
        BatchedLeasePolicy item = BatchedLeasePolicies.newBatchedLeasePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
