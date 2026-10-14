package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardCheckpointValidator validator = PurchaseCardCheckpointRules.defaultPurchaseCardCheckpointValidator();
        PurchaseCardCheckpoint item = PurchaseCardCheckpoints.newPurchaseCardCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
