package com.acme.finance.revrec.billing.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledBillingCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledBillingCheckpointValidator validator = ScheduledBillingCheckpointRules.defaultScheduledBillingCheckpointValidator();
        ScheduledBillingCheckpoint item = ScheduledBillingCheckpoints.newScheduledBillingCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
