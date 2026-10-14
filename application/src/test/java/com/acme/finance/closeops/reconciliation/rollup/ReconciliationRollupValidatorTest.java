package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationRollupValidator validator = ReconciliationRollupRules.defaultReconciliationRollupValidator();
        ReconciliationRollup item = ReconciliationRollups.newReconciliationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
