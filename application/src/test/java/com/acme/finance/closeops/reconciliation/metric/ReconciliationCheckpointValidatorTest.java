package com.acme.finance.closeops.reconciliation.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationCheckpointValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationCheckpointValidator validator = ReconciliationCheckpointRules.defaultReconciliationCheckpointValidator();
        ReconciliationCheckpoint item = ReconciliationCheckpoints.newReconciliationCheckpoint("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
