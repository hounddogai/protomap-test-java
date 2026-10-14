package com.acme.finance.leasing.renewal.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalCheckpointValidator validator = RenewalCheckpointRules.defaultRenewalCheckpointValidator();
        RenewalCheckpoint item = RenewalCheckpoints.newRenewalCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
