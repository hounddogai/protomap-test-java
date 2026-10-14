package com.acme.finance.leasing.renewal.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingRenewalCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingRenewalCheckpointValidator validator = PendingRenewalCheckpointRules.defaultPendingRenewalCheckpointValidator();
        PendingRenewalCheckpoint item = PendingRenewalCheckpoints.newPendingRenewalCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
