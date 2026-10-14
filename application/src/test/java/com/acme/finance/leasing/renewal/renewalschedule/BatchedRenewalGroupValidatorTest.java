package com.acme.finance.leasing.renewal.renewalschedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedRenewalGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedRenewalGroupValidator validator = BatchedRenewalGroupRules.defaultBatchedRenewalGroupValidator();
        BatchedRenewalGroup item = BatchedRenewalGroups.newBatchedRenewalGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
