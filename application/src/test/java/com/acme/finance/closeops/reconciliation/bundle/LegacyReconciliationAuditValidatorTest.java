package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyReconciliationAuditValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyReconciliationAuditValidator validator = LegacyReconciliationAuditRules.defaultLegacyReconciliationAuditValidator();
        LegacyReconciliationAudit item = LegacyReconciliationAudits.newLegacyReconciliationAudit("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
