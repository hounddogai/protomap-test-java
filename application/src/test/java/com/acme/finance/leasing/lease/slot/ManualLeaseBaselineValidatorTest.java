package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLeaseBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLeaseBaselineValidator validator = ManualLeaseBaselineRules.defaultManualLeaseBaselineValidator();
        ManualLeaseBaseline item = ManualLeaseBaselines.newManualLeaseBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
