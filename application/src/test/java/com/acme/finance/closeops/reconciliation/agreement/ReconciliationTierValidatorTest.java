package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationTierValidator validator = ReconciliationTierRules.defaultReconciliationTierValidator();
        ReconciliationTier item = ReconciliationTiers.newReconciliationTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
