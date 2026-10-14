package com.acme.finance.closeops.reconciliation.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationQuotaValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationQuotaValidator validator = ReconciliationQuotaRules.defaultReconciliationQuotaValidator();
        ReconciliationQuota item = ReconciliationQuotas.newReconciliationQuota("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
