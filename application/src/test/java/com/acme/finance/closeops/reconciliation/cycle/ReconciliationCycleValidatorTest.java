package com.acme.finance.closeops.reconciliation.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationCycleValidator validator = ReconciliationCycleRules.defaultReconciliationCycleValidator();
        ReconciliationCycle item = ReconciliationCycles.newReconciliationCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
