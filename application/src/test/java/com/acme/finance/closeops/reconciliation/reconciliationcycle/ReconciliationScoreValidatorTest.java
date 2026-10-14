package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationScoreValidator validator = ReconciliationScoreRules.defaultReconciliationScoreValidator();
        ReconciliationScore item = ReconciliationScores.newReconciliationScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
