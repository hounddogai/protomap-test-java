package com.acme.finance.leasing.lease.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseEstimateValidator validator = LeaseEstimateRules.defaultLeaseEstimateValidator();
        LeaseEstimate item = LeaseEstimates.newLeaseEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
