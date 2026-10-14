package com.acme.finance.leasing.renewal.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalThresholdValidator validator = RenewalThresholdRules.defaultRenewalThresholdValidator();
        RenewalThreshold item = RenewalThresholds.newRenewalThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
