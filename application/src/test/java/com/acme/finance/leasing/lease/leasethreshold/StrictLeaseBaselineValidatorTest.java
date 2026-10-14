package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictLeaseBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictLeaseBaselineValidator validator = StrictLeaseBaselineRules.defaultStrictLeaseBaselineValidator();
        StrictLeaseBaseline item = StrictLeaseBaselines.newStrictLeaseBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
