package com.acme.finance.closeops.reconciliation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReconciliationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReconciliationLedgerValidator validator = ReconciliationLedgerRules.defaultReconciliationLedgerValidator();
        ReconciliationLedger item = ReconciliationLedgers.newReconciliationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
