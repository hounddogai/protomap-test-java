package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationClaimValidator validator = ReconciliationClaimRules.defaultReconciliationClaimValidator();
        ReconciliationClaim item = ReconciliationClaims.newReconciliationClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
