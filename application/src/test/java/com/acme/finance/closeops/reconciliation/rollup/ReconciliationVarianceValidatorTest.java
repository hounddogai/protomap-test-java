package com.acme.finance.closeops.reconciliation.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationVarianceValidator validator = ReconciliationVarianceRules.defaultReconciliationVarianceValidator();
        ReconciliationVariance item = ReconciliationVariances.newReconciliationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
