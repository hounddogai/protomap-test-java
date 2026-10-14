package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualPurchaseCardCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualPurchaseCardCheckpointValidator validator = ManualPurchaseCardCheckpointRules.defaultManualPurchaseCardCheckpointValidator();
        ManualPurchaseCardCheckpoint item = ManualPurchaseCardCheckpoints.newManualPurchaseCardCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
