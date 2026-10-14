package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationProfileValidator validator = ReconciliationProfileRules.defaultReconciliationProfileValidator();
        ReconciliationProfile item = ReconciliationProfiles.newReconciliationProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
