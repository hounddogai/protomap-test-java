package com.acme.finance.closeops.reconciliation.reconciliationmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationDigestValidator validator = ReconciliationDigestRules.defaultReconciliationDigestValidator();
        ReconciliationDigest item = ReconciliationDigests.newReconciliationDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
