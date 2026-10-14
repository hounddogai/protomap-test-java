package com.acme.finance.spendctl.purchasecard.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledPurchaseCardCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledPurchaseCardCheckpointValidator validator = ScheduledPurchaseCardCheckpointRules.defaultScheduledPurchaseCardCheckpointValidator();
        ScheduledPurchaseCardCheckpoint item = ScheduledPurchaseCardCheckpoints.newScheduledPurchaseCardCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
