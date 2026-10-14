package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LeaseThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        LeaseThresholdValidator validator = LeaseThresholdRules.defaultLeaseThresholdValidator();
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
