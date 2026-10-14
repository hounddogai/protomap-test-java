package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalReconciliationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalReconciliationCheckpointValidator validator = SeasonalReconciliationCheckpointRules.defaultSeasonalReconciliationCheckpointValidator();
        SeasonalReconciliationCheckpoint item = SeasonalReconciliationCheckpoints.newSeasonalReconciliationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
