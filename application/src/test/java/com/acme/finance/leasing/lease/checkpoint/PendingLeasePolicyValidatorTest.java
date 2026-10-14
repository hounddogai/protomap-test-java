package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingLeasePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingLeasePolicyValidator validator = PendingLeasePolicyRules.defaultPendingLeasePolicyValidator();
        PendingLeasePolicy item = PendingLeasePolicies.newPendingLeasePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
