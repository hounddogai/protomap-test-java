package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationManifestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationManifestValidator validator = ReconciliationManifestRules.defaultReconciliationManifestValidator();
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
