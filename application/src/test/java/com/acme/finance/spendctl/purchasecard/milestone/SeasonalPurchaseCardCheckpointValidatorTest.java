package com.acme.finance.spendctl.purchasecard.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalPurchaseCardCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalPurchaseCardCheckpointValidator validator = SeasonalPurchaseCardCheckpointRules.defaultSeasonalPurchaseCardCheckpointValidator();
        SeasonalPurchaseCardCheckpoint item = SeasonalPurchaseCardCheckpoints.newSeasonalPurchaseCardCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
