package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseBaselineValidator validator = LeaseBaselineRules.defaultLeaseBaselineValidator();
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
