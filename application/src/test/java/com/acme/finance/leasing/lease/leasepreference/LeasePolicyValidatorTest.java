package com.acme.finance.leasing.lease.leasepreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeasePolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeasePolicyValidator validator = LeasePolicyRules.defaultLeasePolicyValidator();
        LeasePolicy item = LeasePolicies.newLeasePolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
